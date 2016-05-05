@Singleton
public class CustomFactory 
    extends ValueGeneratorFactoryImpl {
  @Override
  protected void customConfigure() throws BindingException {
    bind(PrimeNumber.class).to(PrimeNumberGenerator.class);
  }
}