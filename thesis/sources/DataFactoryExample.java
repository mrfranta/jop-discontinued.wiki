DataFactory df = new DataFactory();

Person person = new Person();
person.setFirstName(df.getFirstName());
person.setLastName(df.getLastName());
person.setNickname(df.getRandomChars(10));

Date minDate = df.getDate(1916, 1, 1);
Date maxDate = new Date();
person.serBirthDate(df.getDateBetween(minDate, maxDate));

person.setGender(df.getItem(Gender.values()));