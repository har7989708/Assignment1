public class subtractorTest {
   public void testSubtract() {
     subtractor sub = new subtractor();
     int result = sub.subtract(5, 3);
     assert(result == 2);
   }
}
