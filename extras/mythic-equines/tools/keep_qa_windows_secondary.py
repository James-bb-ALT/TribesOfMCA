"""Keep test-client and child-process windows on a secondary display."""
import ctypes as c
from ctypes import wintypes as w
import sys
from threading import Event

user = c.WinDLL("user32", use_last_error=True)
kernel = c.WinDLL("kernel32", use_last_error=True)
c.WinDLL("shcore").SetProcessDpiAwareness(2)
INVALID_HANDLE = c.c_void_p(-1).value


class MonitorInfo(c.Structure):
    _fields_ = [("size", w.DWORD), ("rect", w.RECT), ("work", w.RECT), ("flags", w.DWORD)]


class ProcessEntry(c.Structure):
    _fields_ = [("size", w.DWORD), ("usage", w.DWORD), ("pid", w.DWORD),
                ("heap", c.c_size_t), ("module", w.DWORD), ("threads", w.DWORD),
                ("parent", w.DWORD), ("priority", w.LONG), ("flags", w.DWORD),
                ("exe", w.WCHAR * 260)]


monitor_callback = c.WINFUNCTYPE(w.BOOL, w.HMONITOR, w.HDC, c.POINTER(w.RECT), w.LPARAM)
window_callback = c.WINFUNCTYPE(w.BOOL, w.HWND, w.LPARAM)
user.GetMonitorInfoW.argtypes = [w.HMONITOR, c.POINTER(MonitorInfo)]
user.GetWindowRect.argtypes = [w.HWND, c.POINTER(w.RECT)]
user.GetWindowThreadProcessId.argtypes = [w.HWND, c.POINTER(w.DWORD)]
user.IsWindowVisible.argtypes = [w.HWND]
user.GetWindowTextW.argtypes = [w.HWND, w.LPWSTR, c.c_int]
user.MonitorFromWindow.argtypes = [w.HWND, w.DWORD]
user.MonitorFromWindow.restype = w.HMONITOR
user.SetWindowPos.argtypes = [w.HWND, w.HWND, c.c_int, c.c_int, c.c_int, c.c_int, w.UINT]
kernel.CreateToolhelp32Snapshot.argtypes = [w.DWORD, w.DWORD]
kernel.CreateToolhelp32Snapshot.restype = w.HANDLE
kernel.CloseHandle.argtypes = [w.HANDLE]
for api in (kernel.Process32FirstW, kernel.Process32NextW):
    api.argtypes = [w.HANDLE, c.POINTER(ProcessEntry)]


def process_tree(root):
    handle = kernel.CreateToolhelp32Snapshot(2, 0)
    if handle == INVALID_HANDLE:
        return {root}
    parents = {}
    try:
        entry = ProcessEntry(size=c.sizeof(ProcessEntry))
        success = kernel.Process32FirstW(handle, c.byref(entry))
        while success:
            parents.setdefault(entry.parent, []).append(entry.pid)
            success = kernel.Process32NextW(handle, c.byref(entry))
    finally:
        kernel.CloseHandle(handle)
    found = {root}
    pending = [root]
    while pending:
        for child in parents.get(pending.pop(), ()):
            if child not in found:
                found.add(child)
                pending.append(child)
    return found


def keep_on_secondary(pid, done):
    monitors = []

    @monitor_callback
    def find_monitor(handle, _dc, _rect, _param):
        info = MonitorInfo(size=c.sizeof(MonitorInfo))
        if user.GetMonitorInfoW(handle, c.byref(info)) and not info.flags & 1:
            monitors.append((handle, info.work))
        return True

    user.EnumDisplayMonitors(None, None, find_monitor, 0)
    if not monitors:
        print("QA_WINDOW_SECONDARY unavailable", flush=True)
        return
    monitor, area = max(monitors, key=lambda item: item[1].left)
    owned = {pid}
    known = set()

    @window_callback
    def relocate(hwnd, _param):
        owner = w.DWORD()
        user.GetWindowThreadProcessId(hwnd, c.byref(owner))
        if owner.value not in owned or not user.IsWindowVisible(hwnd):
            return True
        if user.MonitorFromWindow(hwnd, 2) == monitor:
            return True
        rect = w.RECT()
        if not user.GetWindowRect(hwnd, c.byref(rect)) or rect.right - rect.left < 100 or rect.bottom - rect.top < 65:
            return True
        title = c.create_unicode_buffer(256)
        user.GetWindowTextW(hwnd, title, len(title))
        pos = len(known) % 6 * 26
        if user.SetWindowPos(hwnd, None, area.left+30+pos, area.top+30+pos, 0, 0, 0x0215):
            if hwnd not in known:
                print(f"QA_WINDOW_SECONDARY pid={owner.value} title={title.value!r}", flush=True)
                known.add(hwnd)
        return True

    while not done.is_set():
        owned = process_tree(pid)
        user.EnumWindows(relocate, 0)
        done.wait(.15)


if __name__ == "__main__":
    done = Event()
    try:
        from threading import Timer
        timer = Timer(int(sys.argv[2]), done.set)
        timer.daemon = True
        timer.start()
        keep_on_secondary(int(sys.argv[1]), done)
    except KeyboardInterrupt:
        done.set()
