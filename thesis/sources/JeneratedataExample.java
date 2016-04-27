public class PersonGenerator implements Generator<Person> {

  Random random = new Random();
  Generator<String> maleNameGen = new MaleNameGenerator();
  Generator<String> femNameGen = new FemaleNameGenerator();
  Generator<String> lastNameGen = new LastNameGenerator();

  public Person generate() {
    Person person = new Person();
    // random gender
    if (random.nextDouble() < 0.5) {
      person.setFirstName(maleNameGen.generate());
      person.setGender(Gender.MALE);
    }
    else {
      person.setFirstName(femNameGen.generate());
      person.setGender(Gender.FEMALE);
    }
    person.setLastName(lastNameGen.generate());

    return person;
  }
}