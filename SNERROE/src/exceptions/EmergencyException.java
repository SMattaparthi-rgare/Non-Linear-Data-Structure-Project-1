package exceptions;

/*
 * Custom Exception for Emergency System
 */
public class EmergencyException extends Exception {

    private String errorCode;

    /*
     * Constructor with message
     */
    public EmergencyException(String message) {
        super(message);
        this.errorCode = "GENERIC_ERROR";
    }

    /*
     * Constructor with message and error code
     */
    public EmergencyException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    /*
     * Get error code
     */
    public String getErrorCode() {
        return errorCode;
    }

    /*
     * String representation
     */
    @Override
    public String toString() {
        return "EmergencyException{" +
                "errorCode='" + errorCode + '\'' +
                ", message='" + getMessage() + '\'' +
                '}';
    }
}