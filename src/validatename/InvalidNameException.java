package validatename;

public class InvalidNameException extends Exception {
   public String toString()
   {
	   return "Name is not Valid";
   }
}
