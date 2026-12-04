import com.sun.source.util.JavacTask;
import javax.tools.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

/** JDK-only parser: validates syntax for Forge source even if ForgeGradle is unavailable.
 * WARNING: This does not check symbols, types, API compatibility, bytecode or mappings. */
public final class JavaSyntaxAudit {
    public static void main(String[] args)throws Exception {
        if(args.length!=1)throw new IllegalArgumentException("Expected project directory");
        Path root=Path.of(args[0]);
        List<Path> sources;
        try(Stream<Path> all=Files.walk(root.resolve("src"))) {
            sources=all.filter(p->p.toString().endsWith(".java")).sorted().toList();
        }
        if(sources.isEmpty())throw new IllegalStateException("No Java sources");
        DiagnosticCollector<JavaFileObject> diagnostics=new DiagnosticCollector<>();
        JavaCompiler javac=ToolProvider.getSystemJavaCompiler();
        if(javac==null)throw new IllegalStateException("Use JDK 17+, not JRE");
        try(StandardJavaFileManager fm=javac.getStandardFileManager(diagnostics,Locale.ROOT,null)){
            var units=fm.getJavaFileObjectsFromPaths(sources);
            JavacTask task=(JavacTask)javac.getTask(null,fm,diagnostics,
                List.of("--release","17","-proc:none","-Xlint:none"),null,units);
            task.parse();
        }
        int errors=0;
        for(var d:diagnostics.getDiagnostics())if(d.getKind()==Diagnostic.Kind.ERROR){
            errors++;System.err.println(d.getSource()+":"+d.getLineNumber()+":"+d.getColumnNumber()+" "+d.getMessage(Locale.ROOT));
        }
        if(errors!=0)throw new AssertionError(errors+" Java 17 syntax errors");
        System.out.println("PASS: Java 17 parsing succeeded for "+sources.size()+" files (type/API checking NOT performed)");
    }
}
