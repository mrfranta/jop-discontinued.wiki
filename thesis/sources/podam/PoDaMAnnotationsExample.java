class Person {
  @PodamStrategyValue(NameStrategy.class)
  private String name;
  
  private Gender gender;
  
  @PodamIntValue(minValue = 0, maxValue = 130)
  private int age;

  public String getName() { return name; }
  
  public void setName(String n) { name = n; }

  public Gender getGender() { return gender; }

  public void setGender(Gender g) { gender = g; }

  public int getAge() { return age; }
  
  public void setAge(int a) { age = a; }
}
...
PodamFactory factory = new PodamFactoryImpl();
Person person = factory.manufacturePojo(Person.class);