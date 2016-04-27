DataFactory df = new DataFactory();

Person person = new Person();
person.setFirstName(df.getFirstName());
person.setLastName(df.getLastName());
person.setGender(df.getItem(Gender.values()));
person.serBirthDate(df.getDateBetween(
    df.getDate(1916, 1, 1), new Date()));