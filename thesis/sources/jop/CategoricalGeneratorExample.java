  @NumberValue(min = 5, max = 15)
  @CategoricalGenerator(
     values = {1, 2, 3}, 
     probabilities = {0.2, 0.5, 0.3}
  )