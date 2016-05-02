@RunWith(Feeder.class)
@Database(id = "db", driver = "com.mysql.jdbc.Driver", 
  url = "jdbc:mysql://localhost:3306/f4jdb",
  user = "root", password = "secret")
public class DatabaseTest { 
  @Test
  @Source(id = "db", selector = "select name from person")
  public void testName(String name) {
    // test person's name
  }

  @Test
  @Source(id = "db", selector = "select * from person")
  public void testPerson(Person person) {
    // test person
  }
} 