package dev.sudhanshu.jresult.exceptions;

/**
 * Exception thrown when an attempt to map or transform an error value in a {Result}
 * fails unexpectedly.
 */
public class ErrorMappingFailedException extends RuntimeException {
    private static final long serialVersionUID = 1;
    
    /**
     * Constructs a new ErrorMappingFailedException with the specified detail message.
     *
     * @param message the detail message explaining why error mapping failed
     */
    public ErrorMappingFailedException(String message) {
        super(message);
    }

    /**
     * Constructs a new ErrorMappingFailedException with the specified detail message and cause.
     *
     * @param message the detail message explaining why error mapping failed
     * @param cause the cause of this exception
     */
    public ErrorMappingFailedException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructs a new ErrorMappingFailedException with the specified cause.
     *
     * @param cause the cause of this exception
     */
    public ErrorMappingFailedException(Throwable cause) {
        super(cause);
    }
}
