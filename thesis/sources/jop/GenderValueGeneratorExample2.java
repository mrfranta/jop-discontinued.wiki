  @CustomValueGenerator(GenderValueGenerator.class)
  @GenderProbability(0.48)
  protected Gender gender;
  
  @Target({ElementType.PARAMETER, ElementType.FIELD})
  @Retention(RetentionPolicy.RUNTIME)
  @CustomParameters
  @interface GenderProbability {
    public double value() default 0.5;
  }
  
  @Singleton
  class GenderValueGenerator implements 
            ValueGenerator<Gender, GenderProbability> {
    
    public Class<Gender> getValueType() { 
      return Gender.class;
    }
  
    public Gender getValue(GenderProbability params) {
      if (Math.random() < params.value()) {
        return Gender.MALE;
      }
      
      return Gender.FEMALE;
    }
  }