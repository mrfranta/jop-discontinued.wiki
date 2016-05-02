@RunWith(Feeder.class)
public class LoginTest {
  @Test
  @Source("userlogin.csv")
  @InvocationCount(5)
  public void testLogin(String name, String password) {
    // test something
  } 
}  