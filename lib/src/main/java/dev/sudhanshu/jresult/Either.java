package dev.sudhanshu.jresult;

import java.util.function.Function;

import java.util.Objects;

/**
 * A right-biased disjoint union of two possible value types.
 *
 * <p>An {@code Either<L, R>} represents a value of one of two possible types:
 * <ul>
 *     <li>{@code Left<L>} — typically used to represent an error or alternative branch</li>
 *     <li>{@code Right<R>} — typically used to represent a successful computation</li>
 * </ul>
 *
 * <p>This implementation is right-biased, meaning {@code map} and {@code flatMap}
 * operate on the right value only.
 *
 * <p>The invariant is strictly enforced: exactly one side is present.
 *
 * @param <L> type of the left value
 * @param <R> type of the right value
 */
public final class Either<L, R> {

    private final L left;
    private final R right;
    private final boolean isRight;

    /**
     * Private constructor enforcing structural invariant.
     */
    private Either(L left, R right, boolean isRight) {
        this.left = left;
        this.right = right;
        this.isRight = isRight;
    }

    /**
     * Creates a left instance.
     *
     * @param value the left value (may be null)
     * @param <L> left type
     * @param <R> right type
     * @return an Either containing the left value
     */
    public static <L, R> Either<L, R> left(L value) {
        return new Either<>(value, null, false);
    }

    /**
     * Creates a right instance.
     *
     * @param value the right value (may be null)
     * @param <L> left type
     * @param <R> right type
     * @return an Either containing the right value
     */
    public static <L, R> Either<L, R> right(R value) {
        return new Either<>(null, value, true);
    }

    /**
     * Indicates whether this instance represents a right value.
     *
     * @return {@code true} if this is a right; {@code false} otherwise
     */
    public boolean isRight() {
        return this.isRight;
    }

    /**
     * Indicates whether this instance represents a left value.
     *
     * @return {@code true} if this is a left; {@code false} otherwise
     */
    public boolean isLeft() {
        return !this.isRight;
    }

    /**
     * Returns the left value.
     *
     * @return the left value
     * @throws IllegalStateException if this is a right
     */
    public L left() {
        if (this.isRight) {
            throw new IllegalStateException("Cannot access left value on a Right");
        }
        return this.left;
    }

    /**
     * Returns the right value.
     *
     * @return the right value
     * @throws IllegalStateException if this is a left
     */
    public R right() {
        if (!this.isRight) {
            throw new IllegalStateException("Cannot access right value on a Left");
        }
        return this.right;
    }

    /**
     * Maps the right value if present.
     *
     * @param mapper function to transform the right value
     * @param <U> new right type
     * @return a new Either with transformed right value, or the same left
     */
    public <U> Either<L, U> map(Function<? super R, ? extends U> mapper) {
        Objects.requireNonNull(mapper);
        if (this.isRight) {
            return Either.right(mapper.apply(this.right));
        }
        return Either.left(this.left);
    }

    /**
     * Transforms whichever side is present.
     *
     * <p>Unlike {@code map} and {@code mapLeft}, this method allows
     * simultaneous transformation of both sides.
     *
     * @param leftMapper function to transform the left value
     * @param rightMapper function to transform the right value
     * @param <L2> new left type
     * @param <R2> new right type
     * @return a new Either with the transformed value
     */
    public <L2, R2> Either<L2, R2> bimap(
            Function<? super L, ? extends L2> leftMapper,
            Function<? super R, ? extends R2> rightMapper) {

        Objects.requireNonNull(leftMapper);
        Objects.requireNonNull(rightMapper);

        if (this.isRight) {
            return Either.right(rightMapper.apply(this.right));
        }
        return Either.left(leftMapper.apply(this.left));
    }

    /**
     * Folds this Either into a single value.
     *
     * @param leftMapper function to apply if left
     * @param rightMapper function to apply if right
     * @param <T> result type
     * @return the folded value
     */
    public <T> T fold(
            Function<? super L, ? extends T> leftMapper,
            Function<? super R, ? extends T> rightMapper) {

        Objects.requireNonNull(leftMapper);
        Objects.requireNonNull(rightMapper);

        return this.isRight
                ? rightMapper.apply(this.right)
                : leftMapper.apply(this.left);
    }

    @Override
    public String toString() {
        return this.isRight
                ? "Right(" + this.right + ")"
                : "Left(" + this.left + ")";
    }
}