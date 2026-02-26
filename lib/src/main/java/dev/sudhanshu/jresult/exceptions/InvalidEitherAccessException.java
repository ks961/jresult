package dev.sudhanshu.jresult.exceptions;

import dev.sudhanshu.jresult.Either;

/**
 * Exception thrown when an attempt to access a value from an {@link Either}
 * fails because the requested side (left or right) is not present.
 * <p>
 * For example, calling {left()} on an Either that contains a right value
 * will throw this exception.
 */
public class InvalidEitherAccessException extends RuntimeException {
    private static final long serialVersionUID = 1;

    /**
     * Constructs a new InvalidEitherAccessException with the specified detail message.
     *
     * @param message the detail message explaining why access failed
     */
    public InvalidEitherAccessException(String message) {
        super(message);
    }

    /**
     * Constructs a new InvalidEitherAccessException with the specified detail message and cause.
     *
     * @param message the detail message explaining why access failed
     * @param cause the cause of this exception
     */
    public InvalidEitherAccessException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructs a new InvalidEitherAccessException with the specified cause.
     *
     * @param cause the cause of this exception
     */
    public InvalidEitherAccessException(Throwable cause) {
        super(cause);
    }
}