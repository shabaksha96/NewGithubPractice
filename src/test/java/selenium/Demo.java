package selenium;

import java.util.Scanner;

class InvalidAgeException extends Exception{
	
	InvalidAgeException(String msg)
	{
		super(msg);
	}
}
class AgeValidator {
	void checkAge(int age)
	{
		try {
			if(age<0 || age >150) 
			{
				throw new InvalidAgeException("Age is Invalid");
			}
			else
			{
				System.out.println("Valid age");
			}
			
		}
		catch(Exception e) {
			System.out.println(e);
		}
		
		
	}
}

public class Demo {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		AgeValidator a = new AgeValidator();
		System.out.println("Enter only int");
		a.checkAge(scan.nextInt());
		
		
	}

}
