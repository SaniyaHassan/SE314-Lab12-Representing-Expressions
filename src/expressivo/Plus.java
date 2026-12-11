package expressivo;

/**
 * An immutable sum of two expressions, for example 1 + x.
 *
 * <p>This is one of the four variants of the Expression datatype, and it is
 * the recursive one together with Times: its two operands are themselves
 * expressions, so a sum can be nested as deeply as the client likes.
 */
public class Plus implements Expression {

    private static final int TAG = 2;   // keeps a sum from hashing like a product

    private final Expression left;
    private final Expression right;

    // Abstraction function:
    //   AF(left, right) = the expression left + right
    // Representation invariant:
    //   left != null and right != null
    // Safety from rep exposure:
    //   both fields are private and final, and Expression is immutable, so
    //   handing the operands out cannot let a client change this sum.

    /**
     * Creates the sum of two expressions.
     *
     * @param left  the left operand
     * @param right the right operand
     * @throws IllegalArgumentException if either operand is null
     */
    public Plus(Expression left, Expression right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("the operands of + must not be null");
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
     * @return the left operand of this sum.
     */
    public Expression left() {
        return left;
    }

    /**
     * @return the right operand of this sum.
     */
    public Expression right() {
        return right;
    }

    /**
     * {@inheritDoc}
     *
     * <p>A sum prints as "(left + right)". The call is recursive: each operand
     * prints itself the same way, and no instanceof is needed because the
     * right toString() is picked by dynamic dispatch.
     */
    @Override
    public String toString() {
        return "(" + left + " + " + right + ")";
    }

    /**
     * {@inheritDoc}
     *
     * <p>A sum is equal to another sum whose left operand is equal to this
     * left operand and whose right operand is equal to this right operand, so
     * 1 + x is not equal to x + 1.
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Plus)) {
            return false;
        }
        Plus that = (Plus) thatObject;
        // recursive: the operands compare themselves
        return this.left.equals(that.left) && this.right.equals(that.right);
    }

    /**
     * {@inheritDoc}
     *
     * <p>The two operands are weighted differently so that 1 + x and x + 1 do
     * not collide, and the tag keeps a sum from hashing like the product of
     * the same two operands.
     */
    @Override
    public int hashCode() {
        return TAG + 31 * left.hashCode() + 37 * right.hashCode();
    }
}
