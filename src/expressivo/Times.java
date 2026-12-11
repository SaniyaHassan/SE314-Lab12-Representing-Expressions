package expressivo;

/**
 * An immutable product of two expressions, for example 2 * x.
 *
 * <p>This is one of the four variants of the Expression datatype, and it is
 * the recursive one together with Plus: its two operands are themselves
 * expressions, so a product can be nested as deeply as the client likes.
 */
public class Times implements Expression {

    private static final int TAG = 3;   // keeps a product from hashing like a sum

    private final Expression left;
    private final Expression right;

    // Abstraction function:
    //   AF(left, right) = the expression left * right
    // Representation invariant:
    //   left != null and right != null
    // Safety from rep exposure:
    //   both fields are private and final, and Expression is immutable, so
    //   handing the operands out cannot let a client change this product.

    /**
     * Creates the product of two expressions.
     *
     * @param left  the left operand
     * @param right the right operand
     * @throws IllegalArgumentException if either operand is null
     */
    public Times(Expression left, Expression right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("the operands of * must not be null");
        }
        this.left = left;
        this.right = right;
        checkRep();
    }

    /**
     * Asserts the representation invariant.
     */
    private void checkRep() {
        assert left != null : "left operand must not be null";
        assert right != null : "right operand must not be null";
    }

    /**
     * @return the left operand of this product.
     */
    public Expression left() {
        return left;
    }

    /**
     * @return the right operand of this product.
     */
    public Expression right() {
        return right;
    }

    /**
     * {@inheritDoc}
     *
     * <p>A product prints as "(left * right)". The call is recursive: each
     * operand prints itself the same way, and no instanceof is needed because
     * the right toString() is picked by dynamic dispatch.
     */
    @Override
    public String toString() {
        return "(" + left + " * " + right + ")";
    }

    /**
     * {@inheritDoc}
     *
     * <p>A product is equal to another product whose left operand is equal to
     * this left operand and whose right operand is equal to this right
     * operand, so 2 * x is not equal to x * 2.
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Times)) {
            return false;
        }
        Times that = (Times) thatObject;
        // recursive: the operands compare themselves
        return this.left.equals(that.left) && this.right.equals(that.right);
    }

    /**
     * {@inheritDoc}
     *
     * <p>The two operands are weighted differently so that 2 * x and x * 2 do
     * not collide, and the tag keeps a product from hashing like the sum of
     * the same two operands.
     */
    @Override
    public int hashCode() {
        return TAG + 41 * left.hashCode() + 43 * right.hashCode();
    }
}
