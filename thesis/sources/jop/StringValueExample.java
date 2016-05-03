  @StringValue(length = 13, fill = '0', 
      target = String.class)
  @DiscreteUniformGenerator(min = 0, max = 999999999)
  private CharSequence personalID;