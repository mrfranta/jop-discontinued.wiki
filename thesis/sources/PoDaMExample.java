PodamFactory factory = new PodamFactoryImpl();

// Vytvori objekt osoby konstruktorem s nejmensim poctem
// parametru a pote setterama naplni atributy
Person person = factory.manufacturePojo(Person.class);

// Vytvori objekt osoby konstruktorem s nejvetsim poctem
// parametru a pote setterama naplni atributy
person = factory.manufacturePojoWithFullData(Person.class);

// Naplni atributy jiz vytvoreneho objektu
person = new Person("Dummy Person")
factory.populatePojo(person);