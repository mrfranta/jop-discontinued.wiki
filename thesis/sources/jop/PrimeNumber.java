@ValueGeneratorAnnotation
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface PrimeNumber {
  int min() default 2; // first prime number
  int max() default Integer.MAX_VALUE; // last prime number
}