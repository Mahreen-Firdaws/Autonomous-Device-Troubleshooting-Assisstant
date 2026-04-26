/**
 * Runs the Lisp and Prolog helpers for troubleshooting output.
 *
 * @author Mahreen Rania
 * @author Delasi Bright-Dokosi
 * @author Martin Khlopin
 * @author Nima Khodabandelu
 * @version 2026-04-26
 */
import java.io.*;
import java.util.*;

public class Backend{

    static List<String> callLisp(String error) {
    List<String> result = new ArrayList<>();

    try {
    // Runs the Lisp script with the detected error code.
        Process p = Runtime.getRuntime().exec(
                new String[]{"sbcl", "--script", "run.lisp", error}
        );

    // Reads process output line by line using standard Java stream wrappers.
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(p.getInputStream())
        );

        String line;
        while ((line = reader.readLine()) != null) { // go through each line (simplified via io lib)
            result.add(line);
        }

    // Waits for the external process to finish before returning results.
        p.waitFor();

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
    // Runs the Prolog query that maps the error to a likely root cause.
        Process p = Runtime.getRuntime().exec(
                new String[]{
                        "swipl",
                        "-s", "fault.pl",
                // -g runs this goal immediately and exits after halt.
                        "-g", "cause(" + error + ",X),write(X),halt."
                }
        );

            // Prolog prints a single line result, so one read is enough.
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(p.getInputStream())
        );

        result = reader.readLine();

            // Waits for the Prolog process to fully complete.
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
