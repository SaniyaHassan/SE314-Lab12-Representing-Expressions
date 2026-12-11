package expressivo;

/**
 * An immutable numeric literal of an expression, for example 2 or 3.5.
 *
 * <p>This is one of the four variants of the Expression datatype.
 */
public class Number implements Expression {

    private final double value;

    // Abstraction function:
    //   AF(value) = the numeric literal whose value is value
    // Representation invariant:
    //   value >= 0, and value is neither NaN nor infinite
    // Safety from rep exposure:
    //   value is private, final and of a primitive type, so it cannot be
    //   reassigned after construction and no reference into the rep is ever
    //   handed out to a client.

    /**
     * Creates a numeric literal.
     *
     * @param value the value of the literal
     * @throws IllegalArgumentException if value is negative, NaN or infinite
     */
    public Number(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("a number must be finite: " + value);
        }
        if (value < 0) {
            throw new IllegalArgumentException("a number must be nonnegative: " + value);
        }
        this.value = value;
        checkRep();
    }

    /**
     * Asserts the representation invariant.
     */
    private void checkRep() {
        assert !Double.isNaN(value) : "value must not be NaN";
        assert !Double.isInfinite(value) : "value must be finite";
        assert value >= 0 : "value must be nonnegative";
    }

    /**
     * @return the value of this literal.
     */
    public double value() {
        return value;
    }

    /**
     * {@inheritDoc}
     *
     * <p>A whole number prints without a decimal point, so 1.000 prints as
     * "1", and any other value prints the way Java prints a double.
     */
    @Override
    public String toString() {
        if (value == Math.rint(value)) {
            return Long.toString((long) value);   // 1.000 prints as 1
        }
        return Double.toString(value);
    }

    /**
     * {@inheritDoc}
     *
     * <p>Two numbers are equal when their values are equal, so 1 and 1.000 are
     * the same expression.
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Number)) {
            return false;
        }
        Number that = (Number) thatObject;
        // compare() instead of ==, so that equals() and hashCode() agree even
        // on the two zeroes a double has
        return Double.compare(this.value, that.value) == 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int hashCode() {
        return Double.hashCode(value);
    }
}
