ObjectPopulator populator = 
    ObjectPopulatorProvider.getObjectPopulator();
List<Person> persons = populator.populate(Person.class, 100);