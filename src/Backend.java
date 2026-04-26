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
    private static final String LISP_SCRIPT = "scripts/run.lisp";
    private static final String PROLOG_RULES = "scripts/fault.pl";

    static class DependencyMismatchException extends Exception {
        DependencyMismatchException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    static List<String> callLisp(String error) throws DependencyMismatchException {
    List<String> result = new ArrayList<>();

    try {
    // Runs the Lisp script with the detected error code.
        Process p = Runtime.getRuntime().exec(
                new String[]{"sbcl", "--script", LISP_SCRIPT, error}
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
        throw new DependencyMismatchException(
                "A required runtime dependency is missing or mismatched. " +
                "SBCL could not be started, or the Lisp script path is unavailable.",
                e
        );
    } catch (InterruptedException e) {
        System.out.println(" Lisp execution interrupted.");
    }

    return result;
}

    static String callProlog(String error) throws DependencyMismatchException {
    String result = "";

    try {
    // Runs the Prolog query that maps the error to a likely root cause.
        Process p = Runtime.getRuntime().exec(
                new String[]{
                        "swipl",
                "-s", PROLOG_RULES,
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
        throw new DependencyMismatchException(
                "A required runtime dependency is missing or mismatched. " +
                "SWI-Prolog could not be started, or the Prolog rules file is unavailable.",
                e
        );
    } catch (InterruptedException e) {
        System.out.println("Prolog execution interrupted.");
    }

    return result;
}
}
