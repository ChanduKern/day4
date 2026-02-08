import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;

public class toolcheck {

    public static void main(String[] args) {

        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();

        if (compiler != null) {
            System.out.println("JDK is installed.");
        } else {
            System.out.println("Only JRE is installed. JDK is required to compile Java programs.");
        }

        System.out.println("\nDifference between JRE and JDK:");
        System.out.println("JRE: Used only to run Java applications.");
        System.out.println("JDK: Used to develop, compile, and run Java applications.");
    }
}
