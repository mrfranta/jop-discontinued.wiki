@NewInstance
public Cat cat; // instance třídy Cat

@NewInstance
@RandomClass(value = {Cat.class, Dog.class},
  probabilities = {0.75, 0.25})
public Animal animal; // instance třídy Cat nebo Dog

@NewInstance
@CustomClassProvider(RandomPetClassProvider.class)
@CustomConstructionStrategy(PetConstructionStrategy.class)
public Animal pet; // instance náhodného domázího mazlíčka 