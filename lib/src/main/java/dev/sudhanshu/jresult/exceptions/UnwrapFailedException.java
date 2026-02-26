package dev.sudhanshu.jresult.exceptions;

/**
 * Exception thrown when an attempt to unwrap a value from a {Result} or {Either}
 * fails because the expected value is not present.
 */
public class UnwrapFailedException extends IllegalStateException {
    private static final long serialVersionUID = 1;

    /**
     * Constructs a new UnwrapFailedException with the specified detail message.
     *
     * @param message the detail message explaining why unwrapping failed
     */
    public UnwrapFailedException(String message) {
        super(message);
    }

    /**
     * Constructs a new UnwrapFailedException with the specified detail message and cause.
     *
     * @param message the detail message explaining why unwrapping failed
     * @param cause the cause of this exception
     */
    public UnwrapFailedException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructs a new UnwrapFailedException with the specified cause.
     *
     * @param cause the cause of this exception
     */
    public UnwrapFailedException(Throwable cause) {
        super(cause);
    }
}
