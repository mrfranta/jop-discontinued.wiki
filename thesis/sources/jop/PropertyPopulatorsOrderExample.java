  @GaussianGenerator(mean = 100, variance = 10)
  @NumberValue(min = 100)
  @ArrayValue(min = 10, max = 100)
  @PropertyPopulatorsOrder({
    ArrayValue.class, // osazuje pole 
    NumberValue.class // omezuje vygenerované hodnoty               
  })
	protected double[] array;