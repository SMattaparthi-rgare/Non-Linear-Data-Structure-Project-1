package exceptions;

/*
 * Exception for Data Structure related errors
 * in SNERROE system (BST, AVL, Graph, Heap, etc.)
 */
public class DataStructureException extends Exception {

    private String errorCode;

    /*
     * Constructor with only message
     */
    public DataStructureException(String message) {
        super(message);
        this.errorCode = "DS_GENERIC_ERROR";
    }

    /*
     * Constructor with message + error code
     */
    public DataStructureException(String message, String errorCode) {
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
        return "DataStructureException{" +
                "errorCode='" + errorCode + '\'' +
                ", message='" + getMessage() + '\'' +
                '}';
    }
}