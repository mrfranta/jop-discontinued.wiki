ObjectPopulator populator = 
    ObjectPopulatorProvider.getObjectPopulator();
List<Person> person = populator.populate(Person.class, 100);