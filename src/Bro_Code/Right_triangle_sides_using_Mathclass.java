package Bro_Code;

import java.util.Scanner;

public class Right_triangle_sides_using_Mathclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		
		double a;
		double b;
		double c;
		
		System.out.print("Enter the length of side A: ");
		a = scanner.nextDouble();
		
		System.out.print("Enter the length of side B: ");
		b = scanner.nextDouble();
		
		c = Math.sqrt(Math.pow(a,2) + Math.pow(b, 2));
		
		System.out.println("he hypotenuse is: " + c);
		
		
		
		System.out.println(Math.PI);
		scanner.close();

	}

}
