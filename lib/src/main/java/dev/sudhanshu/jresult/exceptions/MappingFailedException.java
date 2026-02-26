package dev.sudhanshu.jresult.exceptions;

/**
 * Thrown to indicate that a mapping or transformation operation has failed.
 *
 * <p>This exception is typically used in contexts where an object-to-object,
 * value-to-value, or structural transformation cannot be completed due to
 * invalid input, incompatible types, or processing errors.
 *
 * <p>As a {@link RuntimeException}, this exception is unchecked and does not
 * need to be declared in a method's {@code throws} clause.
 *
 * <p>Common usage scenarios include:
 * <ul>
 *     <li>Data transfer object (DTO) conversions</li>
 *     <li>Domain-to-entity transformations</li>
 *     <li>Functional mapping operations</li>
 *     <li>Serialization or deserialization failures</li>
 * </ul>
 */
public class MappingFailedException extends RuntimeException {
    private static final long serialVersionUID = 1;

    /**
     * Constructs a new MappingFailedException with the specified detail message.
     *
     * @param message the detail message explaining why error mapping failed
     */
    public MappingFailedException(String message) {
        super(message);
    }

    /**
     * Constructs a new MappingFailedException with the specified detail message and cause.
     *
     * @param message the detail message explaining why error mapping failed
     * @param cause the cause of this exception
     */
    public MappingFailedException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructs a new MappingFailedException with the specified cause.
     *
     * @param cause the cause of this exception
     */
    public MappingFailedException(Throwable cause) {
        super(cause);
    }
}
