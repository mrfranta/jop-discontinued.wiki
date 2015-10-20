<p align="justify">As was mentioned in chapter <a href="https://github.com/mrfranta/jop/wiki/Class-analyser">Class analyser</a>, the numerical (and probably all other compatible primitives - it depends on used library for evaluating of expressions) attributes can be dependent on each other. In such case, annotation <code>@Expression</code> can be used, in combination with annotation for generating of value. Usage of <code>@Expression</code> annotation then might look like this:</p>

```java
@NumberValue(
  generator = @GaussianGenerator(mean = 10, variance = 0.5)
)
@Expression("rnd1 * atr1 + ref1.atr1")
protected int rnd1;
```

<p align="justify">Value of the variable <code>rnd1</code> will be determined as result of the provided expression (value of field <code>rnd1</code>). It is possible to refer to all attributes of the same class (<code>atr1</code>) or of the directly referenced classes (<code>ref1.atr1</code>). The expression can process basic arithmetic, as well as invocation of functions from Math library.</p>

<p align="justify">In expressions it may be possible to use attributes from parent classes but it brings problem with ambiguity of parameters because some child <em>Class</em> can have attribute with same name like in parent. There is possibility to prevent overlapping attribute names using annotation <code>@ExpressionVariable</code> which "remaps" attribute name for evaluation of <code>@Expression</code>. If the annotation <code>@ExpressionVariable</code> won't be used, the exception will be probably thrown. Another method is that can be used the value of field which is reachable from the class. Usage of <code>@ExpressionVariable</code> annotation then might look like this:</p>

```java
public class Foo {
  @Ignore
  private int bar = 10;
}

public class Bar extends Foo {
  @NumberValue(
    generator = @GaussianGenerator(mean = 10, variance = 0.5)
  )
  @ExpressionVariable("bar2")
  private int bar;

  @NumberValue(
    generator = @CategoricalGenerator(
      values = {1, 2, 3}, 
      probabilities = {0.2, 0.5, 0.3}
    )
  )
  @Expression("bar + bar2 + foo") // this is valid, bar is from parent, bar2 is from this class
  private int foo;
}
```