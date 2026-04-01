package Bro_Code;

import java.util.Scanner;

public class userInput_error {
	/**If you take Int or double input values before the String input then your output will be clumsy;
	 * The solution is to use: Scanner.nextLine(); below the int/double input values;
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter your age: ");
	    int age = scanner.nextInt();

	    
		System.out.print("Enter your favourite color: ");
		String color = scanner.nextLine();
		
		System.out.println("You are " + age + "years old");
		System.out.println("You like the color " + color);
		
		scanner.close();
	}
	

}
