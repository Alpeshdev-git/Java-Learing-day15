package validatename;

import java.util.Scanner;

public class Maindemo {

	public static void main(String[] args) {
		
		System.out.println("Enter the first and last name");
		Scanner sc=new Scanner(System.in);
		
		String fname=sc.next();
		String lname=sc.next();
		
		Checkname c=new Checkname(fname,lname);
		if(c.Checkname(lname) && c.Checkname(fname))
			{
			 System.out.println("Valid Name " +fname+" "+lname);
			}

	}

}
