class PersonGenerator extends ThreadSafeGenerator<Person> {
  EnhancedRandom enhancedRandom =
   EnhancedRandomBuilder.aNewEnhancedRandomBuilder().build();

  public Class<Person> getGeneratedType() {
    return Person.class;
  }
  
  public ProductWrapper<Person> generate(ProductWrapper<Person> wrapper) {
    Person person = enhancedRandom.nextObject(Person.class);
    return wrapper.wrap(person);
  }
}

@RunWith(Feeder.class)
public class GeneratorTest {
  @Test
  @InvocationCount(100)
  public void test(@Generator("PersonGenerator") Person p) {
    // test person
  }
}