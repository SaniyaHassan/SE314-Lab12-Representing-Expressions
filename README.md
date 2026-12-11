# SE-314 Software Construction - Lab 12: Representing Expressions

Name: Saniya Hassan
CMS: 518930
Class: BESE 15AB

Problem 1 of MIT 6.005 Problem Set 3 (Expressivo):
<https://ocw.mit.edu/ans7870/6/6.005/s16/psets/ps3/>

`Expression.java` is the interface the course staff provide; its name, package
and existing method signatures are unchanged, the data type definition is filled
in, the specs of `toString()`, `equals()` and `hashCode()` are strengthened, and
four creators are added. The four concrete variants are each in their own file,
as the handout requires. Parsing is problem 2 of the problem set, so
`Expression.parse` is left as the stub that came with the starter code.

Eclipse Java project. Sources are in `src/expressivo`, the tests are in
`test/expressivo`.

| File | What it is |
|------|------------|
| `Expression.java` | the immutable, recursive ADT: data type definition, creators, and the specs of `toString()`, `equals()` and `hashCode()` |
| `Number.java` | variant: a nonnegative numeric literal, e.g. `7`, `4.2` |
| `Variable.java` | variant: a case-sensitive variable, e.g. `y`, `Foo` |
| `Plus.java` | variant: a sum, recursive in both operands |
| `Times.java` | variant: a product, recursive in both operands |
| `ExpressionTest.java` | JUnit 4 tests, partitioned per the testing strategy at the top of the file |

## Running the tests

Right-click `ExpressionTest.java` in Eclipse and choose **Run As > JUnit Test**.
All 23 tests should pass.

`ExpressionTest` includes the `testAssertionsEnabled` test that came with the
starter code, so the run needs `-ea` in the VM arguments. Eclipse adds it to
JUnit launch configurations by default.
