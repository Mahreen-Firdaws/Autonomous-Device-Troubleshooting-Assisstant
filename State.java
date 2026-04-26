/**
 * Stores the status text and error code for one part.
 *
 * @author Mahreen Rania
 * @author Delasi Bright-Dokosi
 * @author Martin Khlopin
 * @author Nima Khodabandelu
 * @version 2026-04-26
 */
class State {
    String status;
    String errorCode;

    State(String status, String errorCode) {
        this.status = status;
        this.errorCode = errorCode;
    }
}