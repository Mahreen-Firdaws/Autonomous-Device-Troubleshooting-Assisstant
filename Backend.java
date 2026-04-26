import java.io.*;
import java.util.*;

public class Backend{

    static List<String> callLisp(String error) {
    List<String> result = new ArrayList<>();

    try {
        Process p = Runtime.getRuntime().exec( // creating a process for lisp, run the clisp compiler script and set error check to local class definition 
                new String[]{"sbcl", "--script", "run.lisp", error}
        );

        BufferedReader reader = new BufferedReader( // using the java.io.* library to simplify string manipulation and read
                new InputStreamReader(p.getInputStream())
        );

        String line;
        while ((line = reader.readLine()) != null) { // go through each line (simplified via io lib)
            result.add(line);
        }
        
        p.waitFor(); // parks main thread until clisp script is finished executing completely

        if (result.isEmpty()) {
            System.out.println("Lisp returned no steps.");
        }

    } catch (IOException e) {
        System.out.println(" Could not run Lisp. Check SBCL or file path.");
    } catch (InterruptedException e) {
        System.out.println(" Lisp execution interrupted.");
    }

    return result;
}

    static String callProlog(String error) {
    String result = "";

    try {
        Process p = Runtime.getRuntime().exec(
                new String[]{
                        "swipl",
                        "-s", "fault.pl",
                        "-g", "cause(" + error + ",X),write(X),halt."
                }
        );

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(p.getInputStream())
        );

        result = reader.readLine();

        p.waitFor();

        if (result == null || result.isEmpty()) {
            result = "unknown (no result)";
        }

    } catch (IOException e) {
        System.out.println("Could not run Prolog. Check SWI-Prolog or file path.");
    } catch (InterruptedException e) {
        System.out.println("Prolog execution interrupted.");
    }

    return result;
}
}
