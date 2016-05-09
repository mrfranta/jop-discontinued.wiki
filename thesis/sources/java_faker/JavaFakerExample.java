Faker faker = new Faker(new Locale("cs", "CZ"));

Person person = new Person();
person.setFirstName(faker.name().firstName());
person.setLastName(faker.name().lastName());

Date past = faker.date().past(TimeUnit.DAYS, 365 * 1000);
person.setBirthDate(faker.date().between(past, new Date()));