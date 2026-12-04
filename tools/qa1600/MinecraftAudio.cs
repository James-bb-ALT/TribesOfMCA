using System;
using System.Runtime.InteropServices;
public class MinecraftAudio {
 [ComImport,Guid("BCDE0395-E52F-467C-8E3D-C4579291692E")] class Enumerator {}
 [ComImport,Guid("A95664D2-9614-4F35-A746-DE8DB63617E6"),InterfaceType(ComInterfaceType.InterfaceIsIUnknown)] interface Devices {
 [PreserveSig] int EnumAudioEndpoints(int a,int b,out IntPtr c); [PreserveSig] int GetDefaultAudioEndpoint(int flow,int role,out Device d);
 }
 [ComImport,Guid("D666063F-1587-4E43-81F1-B948E807363F"),InterfaceType(ComInterfaceType.InterfaceIsIUnknown)] interface Device {
 [PreserveSig] int Activate(ref Guid iid,int context,IntPtr activation,[MarshalAs(UnmanagedType.IUnknown)]out object result);
 }
 [ComImport,Guid("77AA99A0-1BD6-484F-8BC7-2C654C9A9B6F"),InterfaceType(ComInterfaceType.InterfaceIsIUnknown)] interface Manager {
 [PreserveSig] int GetAudioSessionControl(IntPtr guid,uint flags,out IntPtr control); [PreserveSig] int GetSimpleAudioVolume(IntPtr guid,uint flags,out IntPtr volume); [PreserveSig] int GetSessionEnumerator(out Sessions sessions);
 }
 [ComImport,Guid("E2F5BB11-0570-40CA-ACDD-3AA01277DEE8"),InterfaceType(ComInterfaceType.InterfaceIsIUnknown)] interface Sessions {
 [PreserveSig] int GetCount(out int count); [PreserveSig] int GetSession(int index,out Control control);
 }
 [ComImport,Guid("BFB7FF88-7239-4FC9-8FA2-07C950BE9C6D"),InterfaceType(ComInterfaceType.InterfaceIsIUnknown)] interface Control {
 [PreserveSig] int GetState(out int state); [PreserveSig] int GetDisplayName(out IntPtr name); [PreserveSig] int SetDisplayName(IntPtr name,IntPtr context); [PreserveSig] int GetIconPath(out IntPtr path); [PreserveSig] int SetIconPath(IntPtr path,IntPtr context); [PreserveSig] int GetGroupingParam(out Guid group); [PreserveSig] int SetGroupingParam(ref Guid group,IntPtr context); [PreserveSig] int RegisterAudioSessionNotification(IntPtr client); [PreserveSig] int UnregisterAudioSessionNotification(IntPtr client); [PreserveSig] int GetSessionIdentifier(out IntPtr id); [PreserveSig] int GetSessionInstanceIdentifier(out IntPtr id); [PreserveSig] int GetProcessId(out uint pid);
 }
 [ComImport,Guid("87CE5498-68D6-44E5-9215-6DA47EF883D8"),InterfaceType(ComInterfaceType.InterfaceIsIUnknown)] interface Volume {
 [PreserveSig] int SetMasterVolume(float level,IntPtr context); [PreserveSig] int GetMasterVolume(out float level); [PreserveSig] int SetMute([MarshalAs(UnmanagedType.Bool)]bool mute,IntPtr context); [PreserveSig] int GetMute([MarshalAs(UnmanagedType.Bool)]out bool mute);
 }
 public static int Mute(uint target) {
 Device device; Marshal.ThrowExceptionForHR(((Devices)new Enumerator()).GetDefaultAudioEndpoint(0,1,out device));
 object instance; var iid=typeof(Manager).GUID; Marshal.ThrowExceptionForHR(device.Activate(ref iid,23,IntPtr.Zero,out instance));
 Sessions sessions; Marshal.ThrowExceptionForHR(((Manager)instance).GetSessionEnumerator(out sessions));
 int count,total=0;sessions.GetCount(out count);
 for(int i=0;i<count;i++){Control control;sessions.GetSession(i,out control);uint pid;control.GetProcessId(out pid);if(pid==target){var volume=(Volume)control;Marshal.ThrowExceptionForHR(volume.SetMute(true,IntPtr.Zero));bool muted;volume.GetMute(out muted);if(muted)total++;}}
 return total;
 }
}
