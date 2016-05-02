class Foo {
  private int bar = 10;
}

class Bar extends Foo {
  @ExpressionVariable("bar2")
  private int bar;
  
  @Expression("bar + bar2 + foo")
  private int foo;
}