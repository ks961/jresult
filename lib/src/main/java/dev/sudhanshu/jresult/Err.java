package dev.sudhanshu.jresult;

import java.util.function.Function;
import java.util.function.Supplier;

import dev.sudhanshu.jresult.exceptions.ErrorMappingFailedException;
import dev.sudhanshu.jresult.exceptions.UnwrapFailedException;

/**
 * Represents a {Result} that contains an error value.
 * <p>
 * This class is a concrete subclass of {Result} where the success value is always {@code null}.
 * Use this class to create a Result that represents a failure.
 *
 * @param <E> the type of the error value
 */
public final class Err<E> extends Result<Void, E> {

    /**
     * Constructs an Err containing the given error value.
     *
     * @param error the error value to wrap in this Result
     */
    public Err(E error) {
        super(null, error);
    }

    @Override
    public Void unwrap() throws UnwrapFailedException {
        throw new UnwrapFailedException("Cannot unwrap an Err type");
    }

    @Override
    public <X extends Throwable> Void unwrapOrThrow(Supplier<? extends X> supplier) throws X, UnwrapFailedException {
        throw new UnwrapFailedException("Cannot unwrap an Err type");
    }

    @Override
    public E unwrapErr() throws UnwrapFailedException {
        if(this.error == null) {
            throw new UnwrapFailedException("Cannot unwrap an Ok type");
        }
        
        return this.error;
    }
    
    @Override
    public <M> Result<Void, M> mapErr(Function<? super E, ? extends M> mapper) throws ErrorMappingFailedException {
        if(this.error == null) {
            throw new ErrorMappingFailedException("Cannot unwrap an Ok type");
        }
        
        return new Err<>(mapper.apply(this.error));
    }
        
    @Override
    @SuppressWarnings("unchecked")
    public <M> Result<M, E> map(Function<? super Void, ? extends M> mapper) {
        return (Result<M, E>) this;
    }
    
    @Override
    @SuppressWarnings("unchecked")
    public <M> Result<M, E> flatMap(Function<Void, Result<M, E>> mapper) {
        return (Result<M, E>) this;
    }

    @Override
    public <R> R match(Function<Void, R> okMatcher, Function<E, R> errMatcher) {
        return errMatcher.apply(this.error);
    }

    @Override
    public Void expect(String message) throws IllegalStateException {
        throw new IllegalStateException(message + " : " + error);
    }

    @Override
    public String toString() {
        return "Err(" + this.error + ")";
    }
}
