package validatename;

public class Checkname {
            String fname;
            String lname;
            
            
            public Checkname(String s1,String s2)
            {
            	this.fname=s1;
            	this.lname=s2;
            }
            
           public boolean Checkname(String s)
           {
        	  try {
        		  if (!(s.charAt(0) >= 'A' && s.charAt(0) <= 'Z')) {
        			    throw new InvalidNameException();
        			}
            	  
            	 {
            		  for(int i=1;i<s.length();i++)
            		  {
            		  char c = s.charAt(i);
                      if (!(c >= 'a' && c <= 'z')) {
                          throw new InvalidNameException();
                      }
            	   }
            		  return true;
            	 }
//            	  System.out.println("valid name"); 
            	
        	  }catch(InvalidNameException e)
        	  {
        		  System.out.println(e.toString());
        		  return false;
        	  }
        	  
           }
}
