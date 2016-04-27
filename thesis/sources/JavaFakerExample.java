Faker faker = new Faker(new Locale("cs", "CZ"));

Person person = new Person();
person.setFirstName(faker.name().firstName());
person.setLastName(faker.name().lastName());

Date minDate = faker.date().past(TimeUnit.DAYS, 365 * 1000);
Date maxDate = new Date();
person.serBirthDate(faker.date().between(minDate, maxDate));