package dev.sudhanshu.jresult;

import java.util.function.Function;
import java.util.function.Supplier;

import dev.sudhanshu.jresult.exceptions.ErrorMappingFailedException;
import dev.sudhanshu.jresult.exceptions.UnwrapFailedException;

/**
 * Represents a computation that can either succeed with a value of type T
 * or fail with an error of type E.
 * <p>
 * This is similar to the Rust `Result` type or the `Either` type in functional programming:
 * <ul>
 *     <li>If the computation succeeds, the {@code value} field is non-null and {@code error} is null.</li>
 *     <li>If the computation fails, the {@code error} field is non-null and {@code value} is null.</li>
 * </ul>
 * <p>
 * This class is abstract; use the static factory methods {Ok(Object)} and {Err(Object)}
 * to create instances.
 *
 * @param <T> the type of the success value
 * @param <E> the type of the error value
 */
public abstract class Result<T, E> {
    
    /** The success value, or null if this Result represents an error. */
    protected final T value;

    /** The error value, or null if this Result represents a success. */
    protected final E error;

    /**
     * Protected constructor. Use {Ok(Object)} or {Err(Object)} to create instances.
     *
     * @param value the success value (may be null if this is an error)
     * @param error the error value (may be null if this is a success)
     */
    protected Result(T value, E error) {
        this.value = value;
        this.error = error;
    }
    
    /**
     * Returns the wrapped success value if present.
     *
     * @return the value of type T
     * @throws UnwrapFailedException if the Result is an error
     */
    public abstract T unwrap() throws UnwrapFailedException;

    /**
     * Returns the wrapped value as a Right, or a provided default as a Left if the value is null.
     *
     * @param elseValue the value to return as Left if this Result contains no value
     * @param <O> the type of the alternative value
     * @return Either containing Left(elseValue) if value is null, otherwise Right(value)
     */
    <O> Either<O, T> unwrapOrElse(O elseValue) {
        if (this.value == null) {
            return Either.left(elseValue);
        }
        return Either.right(this.value);
    }

    /**
     * Returns the wrapped success value if present, or throws an exception provided by a Supplier.
     *
     * @param supplier the Supplier providing the exception to throw if value is absent
     * @param <X> the type of Throwable the supplier provides
     * @return the value of type T
     * @throws X if the Result is an error
     * @throws UnwrapFailedException for if unwrap fails
     */
    public abstract <X extends Throwable> T unwrapOrThrow(Supplier<? extends X> supplier) throws X, UnwrapFailedException;

    /**
     * Returns the wrapped error value if present.
     *
     * @return the error value of type E
     * @throws UnwrapFailedException if the Result contains a success value instead
     */
    public abstract E unwrapErr() throws UnwrapFailedException;

    /**
     * Transforms the successful value of this result using the provided mapping function,
     * preserving the error state if present.
     *
     * <p>If this instance represents a successful value, the {@code mapper} function
     * is applied to that value and a new {@code Result} containing the mapped value
     * is returned. If this instance represents an error, the same error is propagated
     * unchanged and the mapper is not invoked.</p>
     *
     * <p>This method enables covariant transformation of the success type while
     * keeping the error type {@code E} intact.</p>
     *
     * @param mapper function used to transform the successful value
     * @param <M>    the target type of the mapped successful value
     * @return a new {@code Result} containing the mapped value if successful,
     *         or the original error if this instance represents a failure
     * @throws NullPointerException      if {@code mapper} is {@code null}
     */
    public abstract <M> Result<M, E> map(
        Function<? super T, ? extends M> mapper
    );


    /**
     * Chains a computation that itself returns a {@code Result}, propagating errors
     * and avoiding nested {@code Result} instances.
     *
     * <p>If this instance represents a successful value, the provided {@code mapper}
     * is invoked with that value and its returned {@code Result} is returned directly.
     * If this instance represents an error, the mapper is not invoked and the same
     * error is propagated unchanged.</p>
     *
     * <p>This method enables sequential composition of dependent operations that may
     * fail, commonly referred to as monadic binding. It differs from {@link #map}
     * in that the mapping function itself returns a {@code Result}, and the outcome
     * is flattened rather than wrapped in an additional {@code Result} layer.</p>
     *
     * @param mapper function that transforms the successful value into another {@code Result}
     * @param <M>    the success type of the resulting {@code Result}
     * @return the {@code Result} produced by the mapper if successful,
     *         or the original error if this instance represents a failure
     * @throws NullPointerException if {@code mapper} is {@code null} or returns {@code null}
     */
    public abstract <M> Result<M, E> flatMap(
            Function<T, Result<M, E>> mapper
    );

    /**
     * Applies a mapping function to the error value if present, returning the mapped result.
     *
     * @param mapper the function to transform the error value
     * @param <M> the type of the mapped error
     * @return the transformed error value of type M
     * @throws ErrorMappingFailedException if an error occurs during mapping
     */
    public abstract <M> Result<T, M> mapErr(Function<? super E, ? extends M> mapper) throws ErrorMappingFailedException;

    /**
     * Returns true if this Result contains a success value.
     *
     * @return true if success, false otherwise
     */
    public boolean isOk() {
        return value != null;
    }

    /**
     * Returns true if this Result contains an error value.
     *
     * @return true if error, false otherwise
     */
    public boolean isErr() {
        return error != null;
    }

    /**
     * Performs pattern matching on this result by applying one of the provided functions,
     * depending on whether this instance represents a success (ok) or a failure (error).
     *
     * <p>If this instance is in the successful state, {@code okMatcher} is invoked with
     * the contained value. If this instance is in the error state, {@code errMatcher}
     * is invoked with the contained error.</p>
     *
     * <p>This method enforces total handling of both states and produces a value of
     * type {@code R}, allowing transformation without exposing internal representation.</p>
     *
     * @param okMatcher  function to apply if this instance represents a successful value
     * @param errMatcher function to apply if this instance represents an error value
     * @param <R>        the return type produced by either matcher
     * @return the result of applying the corresponding matcher function
     * @throws NullPointerException if either {@code okMatcher} or {@code errMatcher} is {@code null}
     */
    public abstract <R> R match(
        Function<T, R> okMatcher,
        Function<E, R> errMatcher
    );

    /**
     * Returns the contained successful value if present; otherwise throws an exception
     * with the provided message.
     *
     * <p>If this instance represents an error, an exception is thrown containing the
     * supplied {@code message}. The exact exception type should be documented by
     * concrete implementations.</p>
     *
     * <p>This method is intended for cases where the presence of a successful value
     * is logically guaranteed and failure is considered unrecoverable.</p>
     *
     * @param message the exception message to use if this instance represents an error
     * @return the contained successful value
     * @throws RuntimeException if this instance represents an error
     */
    public abstract T expect(String message);


    /**
     * Creates a Result representing a successful value.
     *
     * @param value the success value
     * @param <OK_TYPE> the type of the success value
     * @return a Result containing the given success value
     */
    public static <OK_TYPE> Result<OK_TYPE, Void> ok(OK_TYPE value) {
        return new Ok<OK_TYPE>(value);
    }

    /**
     * Creates a Result representing an error value.
     *
     * @param error the error value
     * @param <ERR_TYPE> the type of the error value
     * @return a Result containing the given error
     */
    public static <ERR_TYPE> Result<Void, ERR_TYPE> err(ERR_TYPE error) {
        return new Err<ERR_TYPE>(error);
    }
}
