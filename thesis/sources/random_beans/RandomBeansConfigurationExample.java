EnhancedRandom enhancedRandom = 
  EnhancedRandomBuilder.aNewEnhancedRandomBuilder()
    .randomize(FieldDefinitionBuilder.field()
      .named("name").ofType(String.class)
      .inClass(Person.class).get(), new NameRandomizer())
    .exclude(FieldDefinitionBuilder.field()
      .named("age").ofType(Integer.class)
      .inClass(Person.class).get())  
    .build();
Person person = enhancedRandom.nextObject(Person.class);