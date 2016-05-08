@Singleton
public class CustomVGF extends ValueGeneratorFactoryImpl {
  protected void customConfigure() throws BindingException {
    bind(PrimeNumber.class).to(PrimeNumberGenerator.class);
  }
}