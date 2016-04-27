class Person {
  @Randomizer(NameRandomizer.class)
  private String name;
  // implicit generator
  private Gender gender;
  @Exclude
  private int age;
}
...
EnhancedRandom enhancedRandom = 
  EnhancedRandomBuilder.aNewEnhancedRandomBuilder().build();
Person person = enhancedRandom.nextObject(Person.class);