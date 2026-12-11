package expressivo;

/**
 * An immutable variable of an expression, for example x or Foo.
 *
 * <p>This is one of the four variants of the Expression datatype.
 */
public class Variable implements Expression {

    private final String name;

    // Abstraction function:
    //   AF(name) = the variable called name
    // Representation invariant:
    //   name is one or more letters, and nothing else
    // Safety from rep exposure:
    //   name is private and final, and String is itself immutable, so the
    //   client cannot change the rep through the reference it gets back.

    /**
     * Creates a variable.
     *
     * @param name the name of the variable, one or more letters, case
     *             sensitive
     * @throws IllegalArgumentException if name is null or is not made only of
     *         letters
     */
    public Variable(String name) {
        if (name == null || !name.matches("[a-zA-Z]+")) {
            throw new IllegalArgumentException("a variable must be one or more letters: " + name);
        }
        this.name = name;
        checkRep();
    }

    /**
     * Asserts the representation invariant.
     */
    private void checkRep() {
        assert name != null : "name must not be null";
        assert name.matches("[a-zA-Z]+") : "name must be one or more letters";
    }

    /**
     * @return the name of this variable.
     */
    public String name() {
        return name;
    }

    /**
     * {@inheritDoc}
     *
     * <p>A variable prints as its own name.
     */
    @Override
    public String toString() {
        return name;
    }

    /**
     * {@inheritDoc}
     *
     * <p>Variable names are case sensitive, so x and X are two different
     * variables and are not equal.
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof Variable)) {
            return false;
        }
        Variable that = (Variable) thatObject;
        return this.name.equals(that.name);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
