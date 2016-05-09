  @CustomValueGenerator(GenderValueGenerator.class)
  protected Gender gender;
  
  @Singleton
  class GenderValueGenerator implements 
            ValueGenerator<Gender, EmptyParameters> {

    public Class<Gender> getValueType() { 
      return Gender.class;
    }
  
    public Gender getValue(EmptyParameters params) {
      if (Math.random() < 0.5) {
        return Gender.MALE;
      }
      
      return Gender.FEMALE;
    }
  }