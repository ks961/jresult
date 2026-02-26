package dev.sudhanshu.jresult;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

import dev.sudhanshu.jresult.exceptions.ErrorMappingFailedException;
import dev.sudhanshu.jresult.exceptions.MappingFailedException;
import dev.sudhanshu.jresult.exceptions.UnwrapFailedException;

/**
 * Represents a {@link Result} that contains a success value.
 * <p>
 * This class is a concrete subclass of {@link Result} where the error value is always {@code null}.
 * Use this class to create a Result that represents a successful computation.
 *
 * @param <T> the type of the success value
 */
public final class Ok<T> extends Result<T, Void> {

    /**
     * Constructs an Ok containing the given success value.
     *
     * @param value the success value to wrap in this Result
     */
    public Ok(T value) {
        super(value, null);
    }

    @Override
    public T unwrap() throws UnwrapFailedException {
        if(this.value == null) {
            throw new UnwrapFailedException("unwrap failed");
        }

        return this.value;
    }
    
    @Override
    public <X extends Throwable> T unwrapOrThrow(Supplier<? extends X> supplier) throws X, ErrorMappingFailedException {
        if(this.value == null) {
            var err = supplier.get();

            if(err == null) {
                throw new ErrorMappingFailedException("null was found, expected a throwable");
            }
            
            throw err;
        } else {
            return this.value;
        }
    }

    @Override
    public Void unwrapErr() throws UnwrapFailedException {
        throw new UnwrapFailedException("Cannot unwrap Ok type as error");
    }
            
    @Override
    public <M> Result<T, M> mapErr(Function<? super Void, ? extends M> mapper) throws ErrorMappingFailedException {
        throw new ErrorMappingFailedException("Cannot use mapErr for Ok type as error");
    }

    @Override
    public <M> Result<M, Void> map(Function<? super T, ? extends M> mapper) {
        return new Ok<>(mapper.apply(this.value));
    }

    @Override
    public <M> Result<M, Void> flatMap(Function<T, Result<M, Void>> mapper) throws MappingFailedException {
        return Objects.requireNonNull(mapper.apply(this.value));
    }

    @Override
    public <R> R match(Function<T, R> okMatcher, Function<Void, R> errMatcher) {
        return okMatcher.apply(this.value);
    }

    @Override
    public T expect(String message) {
        return this.value;
    }

    @Override
    public String toString() {
        return "Ok(" + this.value + ")";
    }
}
