/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

/**
 * An immutable data type representing a polynomial expression of:
 *   + and *
 *   nonnegative integers and floating-point numbers
 *   variables (case-sensitive nonempty strings of letters)
 *
 * <p>PS3 instructions: this is a required ADT interface.
 * You MUST NOT change its name or package or the names or type signatures of existing methods.
 * You may, however, add additional methods, or strengthen the specs of existing methods.
 * Declare concrete variants of Expression in their own Java source files.
 */
public interface Expression {

    // Datatype definition
    //   Expression = Number(value:double)
    //              + Variable(name:String)
    //              + Plus(left:Expression, right:Expression)
    //              + Times(left:Expression, right:Expression)
    //
    //   Number and Variable are the base cases, Plus and Times are the
    //   recursive ones, so an Expression is an abstract syntax tree whose
    //   leaves are numbers and variables and whose internal nodes are the two
    //   operators.
    //
    //   Concrete syntax of the input, such as parentheses and whitespace, is
    //   not represented anywhere in the AST. Grouping is carried by the shape
    //   of the tree instead, so "1 + x", "1+x" and "(1+x)" all build the very
    //   same Expression.
    //
    //   Every variant is immutable, so an Expression can be shared freely
    //   between clients and used as a key in a hash table.

    /**
     * Parse an expression.
     * @param input expression to parse, as defined in the PS3 handout.
     * @return expression AST for the input
     * @throws IllegalArgumentException if the expression is invalid
     */
    public static Expression parse(String input) {
        // parsing is problem 2 of the problem set; problem 1 only asks for the
        // datatype itself, so the stub the course staff provided is left as it is
        throw new RuntimeException("unimplemented");
    }

    /**
     * Creates a numeric literal.
     * @param value value of the literal, must be nonnegative, not NaN and not infinite
     * @return an Expression representing value
     * @throws IllegalArgumentException if value is negative, NaN or infinite
     */
    public static Expression number(double value) {
        return new Number(value);
    }

    /**
     * Creates a variable.
     * @param name name of the variable, a nonempty string of letters, case
     *             sensitive, so that x and X are two different variables
     * @return an Expression representing the variable called name
     * @throws IllegalArgumentException if name is null or is not a nonempty
     *         string of letters
     */
    public static Expression variable(String name) {
        return new Variable(name);
    }

    /**
     * Creates the sum of two expressions.
     * @param left left operand
     * @param right right operand
     * @return an Expression representing left + right
     * @throws IllegalArgumentException if either operand is null
     */
    public static Expression plus(Expression left, Expression right) {
        return new Plus(left, right);
    }

    /**
     * Creates the product of two expressions.
     * @param left left operand
     * @param right right operand
     * @return an Expression representing left * right
     * @throws IllegalArgumentException if either operand is null
     */
    public static Expression times(Expression left, Expression right) {
        return new Times(left, right);
    }

    /**
     * @return a parsable representation of this expression, such that
     * for all e:Expression, e.equals(Expression.parse(e.toString())).
     *
     * <p>Strengthened spec: the representation is built recursively and is
     * fully parenthesized.
     * <ul>
     *   <li>a number prints as its value, and a value that happens to be a
     *       whole number prints with no decimal point, so 1.000 prints as
     *       "1";</li>
     *   <li>a variable prints as its name;</li>
     *   <li>a sum prints as "(left + right)" and a product as
     *       "(left * right)", with exactly one space on each side of the
     *       operator.</li>
     * </ul>
     * The string is always a valid expression with the same mathematical
     * meaning as this one, and because every operator carries its own pair of
     * brackets the grouping of the tree survives the trip to text.
     */
    @Override
    public String toString();

    /**
     * @param thatObject any object
     * @return true if and only if this and thatObject are structurally-equal
     * Expressions, as defined in the PS3 handout.
     *
     * <p>Strengthened spec: two expressions are structurally equal when they
     * contain the same numbers, variables and operators, in the same
     * left-to-right order, grouped in the same way. Equality is decided by the
     * shape of the tree rather than by the text it was written as, so the AST
     * for "1 + x" is not equal to the AST for "x + 1", but it is equal to the
     * ASTs for "1+x", "(1+x)" and "(1)+(x)".
     *
     * <p>For an n-ary grouping with n greater than 2, this ADT specifies that
     * the grouping is part of the expression: the AST for "3 + 4 + 5" is equal
     * to itself and to the AST for "(3 + 4 + 5)", but the AST for "(3 + 4) + 5"
     * is not equal to the AST for "3 + (4 + 5)", because those are two
     * different trees.
     *
     * <p>Two numbers are equal when their values are equal, so the ASTs for
     * "x + 1" and "x + 1.000" are equal. Variable names are case sensitive.
     */
    @Override
    public boolean equals(Object thatObject);

    /**
     * @return hash code value consistent with the equals() definition of structural
     * equality, such that for all e1,e2:Expression,
     *     e1.equals(e2) implies e1.hashCode() == e2.hashCode()
     */
    @Override
    public int hashCode();

}
