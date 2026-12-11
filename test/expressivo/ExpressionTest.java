/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package expressivo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

/**
 * Tests for the Expression abstract data type.
 */
public class ExpressionTest {

    // Testing strategy
    //
    //   creators and producers
    //     number:   whole value, fractional value, zero;
    //               negative, NaN, infinite
    //     variable: one letter, several letters, upper case, lower case;
    //               empty, a digit in the name, null
    //     plus, times: both operands base cases, one operand recursive,
    //               both operands recursive; a null operand
    //
    //   toString()
    //     one variant at a time: number, variable, sum, product
    //     nesting: one level, several levels, left grouped against right grouped
    //     number formatting: whole value, value written with extra zeroes,
    //               fractional value
    //     output is a valid expression: brackets balance
    //
    //   equals()
    //     equal: reflexive, symmetric, transitive;
    //            written with different concrete syntax;
    //            1 against 1.000
    //     not equal: operands swapped, grouping changed, variable case changed,
    //            sum against product, number against variable
    //     not an Expression at all: a String, an Integer, null
    //
    //   hashCode()
    //     equal expressions hash the same, on every variant
    //     the hash does not change between calls
    //     equal expressions behave as one key in a HashSet and in a HashMap

    // a few expressions the tests reuse
    private final Expression one = Expression.number(1);
    private final Expression two = Expression.number(2);
    private final Expression x = Expression.variable("x");
    private final Expression y = Expression.variable("y");

    @Test(expected=AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }

    // ----- creators and producers -----

    @Test
    public void testNumberRefusesValuesOutsideTheRepInvariant() {
        assertThrows(IllegalArgumentException.class, () -> Expression.number(-1));
        assertThrows(IllegalArgumentException.class, () -> Expression.number(-0.5));
        assertThrows(IllegalArgumentException.class, () -> Expression.number(Double.NaN));
        assertThrows(IllegalArgumentException.class,
                () -> Expression.number(Double.POSITIVE_INFINITY));
    }

    @Test
    public void testVariableRefusesAnythingThatIsNotLetters() {
        assertThrows(IllegalArgumentException.class, () -> Expression.variable(""));
        assertThrows(IllegalArgumentException.class, () -> Expression.variable("x1"));
        assertThrows(IllegalArgumentException.class, () -> Expression.variable("two words"));
        assertThrows(IllegalArgumentException.class, () -> Expression.variable(null));
    }

    @Test
    public void testOperatorsRefuseANullOperand() {
        assertThrows(IllegalArgumentException.class, () -> Expression.plus(one, null));
        assertThrows(IllegalArgumentException.class, () -> Expression.plus(null, one));
        assertThrows(IllegalArgumentException.class, () -> Expression.times(x, null));
        assertThrows(IllegalArgumentException.class, () -> Expression.times(null, x));
    }

    // ----- toString() -----

    @Test
    public void testToStringOfANumber() {
        assertEquals("7", Expression.number(7).toString());
        assertEquals("0", Expression.number(0).toString());
        assertEquals("a whole value should print without a decimal point",
                "1", Expression.number(1.000).toString());
        assertEquals("3.5", Expression.number(3.5).toString());
    }

    @Test
    public void testToStringOfAVariable() {
        assertEquals("x", x.toString());
        assertEquals("Foo", Expression.variable("Foo").toString());
        assertEquals("X", Expression.variable("X").toString());
    }

    @Test
    public void testToStringOfASumAndAProduct() {
        assertEquals("(1 + x)", Expression.plus(one, x).toString());
        assertEquals("(2 * y)", Expression.times(two, y).toString());
    }

    @Test
    public void testToStringOfNestedExpressions() {
        Expression nested = Expression.times(Expression.plus(one, x), Expression.plus(two, y));
        assertEquals("((1 + x) * (2 + y))", nested.toString());
    }

    @Test
    public void testToStringKeepsTheGrouping() {
        Expression leftGrouped = Expression.plus(
                Expression.plus(Expression.number(3), Expression.number(4)),
                Expression.number(5));
        Expression rightGrouped = Expression.plus(Expression.number(3),
                Expression.plus(Expression.number(4), Expression.number(5)));
        assertEquals("((3 + 4) + 5)", leftGrouped.toString());
        assertEquals("(3 + (4 + 5))", rightGrouped.toString());
        assertNotEquals(leftGrouped.toString(), rightGrouped.toString());
    }

    @Test
    public void testToStringIsAValidExpressionWithBalancedBrackets() {
        Expression deep = x;
        for (int i = 1; i <= 5; i++) {
            deep = Expression.times(Expression.plus(deep, Expression.number(i)), y);
        }
        String printed = deep.toString();
        int open = 0;
        for (int i = 0; i < printed.length(); i++) {
            if (printed.charAt(i) == '(') {
                open++;
            } else if (printed.charAt(i) == ')') {
                open--;
            }
            assertTrue("a bracket was closed before it was opened", open >= 0);
        }
        assertEquals("the brackets should balance out", 0, open);
    }

    // ----- equals() -----

    @Test
    public void testEqualsIsReflexiveSymmetricAndTransitive() {
        Expression first = Expression.plus(one, x);
        Expression second = Expression.plus(Expression.number(1), Expression.variable("x"));
        Expression third = Expression.plus(Expression.number(1.000), Expression.variable("x"));

        assertEquals(first, first);
        assertEquals(first, second);
        assertEquals(second, first);
        assertEquals(second, third);
        assertEquals(first, third);
    }

    @Test
    public void testConcreteSyntaxIsNotPartOfTheExpression() {
        // "1 + x", "1+x", "(1+x)" and "(1)+(x)" all build this same tree
        assertEquals(Expression.plus(one, x),
                Expression.plus(Expression.number(1), Expression.variable("x")));
    }

    @Test
    public void testOrderOfTheOperandsMatters() {
        assertNotEquals(Expression.plus(one, x), Expression.plus(x, one));
        assertNotEquals(Expression.times(two, y), Expression.times(y, two));
    }

    @Test
    public void testGroupingMatters() {
        Expression leftGrouped = Expression.plus(
                Expression.plus(Expression.number(3), Expression.number(4)),
                Expression.number(5));
        Expression rightGrouped = Expression.plus(Expression.number(3),
                Expression.plus(Expression.number(4), Expression.number(5)));
        assertNotEquals(leftGrouped, rightGrouped);
    }

    @Test
    public void testTheSameGroupingIsEqualToItself() {
        Expression leftGrouped = Expression.plus(
                Expression.plus(Expression.number(3), Expression.number(4)),
                Expression.number(5));
        Expression sameAgain = Expression.plus(
                Expression.plus(Expression.number(3), Expression.number(4)),
                Expression.number(5));
        assertEquals(leftGrouped, sameAgain);
    }

    @Test
    public void testNumbersWrittenDifferentlyButOfTheSameValueAreEqual() {
        assertEquals(Expression.plus(x, Expression.number(1)),
                Expression.plus(x, Expression.number(1.000)));
        assertNotEquals(Expression.number(1), Expression.number(1.5));
    }

    @Test
    public void testVariableNamesAreCaseSensitive() {
        assertNotEquals(Expression.variable("x"), Expression.variable("X"));
    }

    @Test
    public void testDifferentVariantsAreNeverEqual() {
        assertNotEquals(Expression.plus(two, x), Expression.times(two, x));
        assertNotEquals(Expression.number(1), Expression.variable("x"));
    }

    @Test
    public void testNothingThatIsNotAnExpressionIsEqual() {
        assertFalse(Expression.plus(one, x).equals("(1 + x)"));
        assertFalse(Expression.number(1).equals(null));
        assertFalse(x.equals(Integer.valueOf(1)));
    }

    // ----- hashCode() -----

    @Test
    public void testEqualExpressionsHaveEqualHashCodes() {
        assertEquals(Expression.number(1).hashCode(), Expression.number(1.000).hashCode());
        assertEquals(Expression.variable("x").hashCode(), Expression.variable("x").hashCode());
        assertEquals(Expression.plus(one, x).hashCode(),
                Expression.plus(Expression.number(1), Expression.variable("x")).hashCode());
        assertEquals(Expression.times(two, y).hashCode(),
                Expression.times(Expression.number(2), Expression.variable("y")).hashCode());
    }

    @Test
    public void testTheHashCodeDoesNotChangeBetweenCalls() {
        Expression expression = Expression.times(Expression.plus(one, x), y);
        int first = expression.hashCode();
        assertEquals(first, expression.hashCode());
        assertEquals(first, expression.hashCode());
    }

    @Test
    public void testEqualExpressionsAreOneKeyInAHashSet() {
        Set<Expression> set = new HashSet<Expression>();
        set.add(Expression.plus(one, x));
        set.add(Expression.plus(Expression.number(1), Expression.variable("x")));
        assertEquals(1, set.size());

        set.add(Expression.plus(x, one));
        assertEquals("x + 1 is a different expression from 1 + x", 2, set.size());
    }

    @Test
    public void testEqualExpressionsFindEachOtherInAHashMap() {
        Map<Expression, String> map = new HashMap<Expression, String>();
        map.put(Expression.plus(one, x), "one plus x");
        assertEquals("one plus x",
                map.get(Expression.plus(Expression.number(1), Expression.variable("x"))));
        assertNull(map.get(Expression.plus(x, one)));
    }
}
