RandomDataGenerator rdg = new RandomDataGenerator();
Person person = (Person)rdg.generate(
                  new GenConfig()
                    .name(Name.Firstname, "firstName")
                    .name(Name.Lastname, "lastName")
                    .randomObject(
                      new GenConfig()
                        .randomFromStringList("age", 
                            "10, 20, 30, 40, 50, 60, 70")
                      , "myAge"
                      , Age.class
                    )
                  ,Person.class);
