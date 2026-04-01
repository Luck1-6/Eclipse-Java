package Bro_Code;

import java.util.Scanner;

public class Area_of_rectangle$userInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double width = 0;
		double height = 0;
		double area = 0; 
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter the width: ");
		width = scanner.nextDouble();
		
		System.out.print("Enter the height: ");
		height = scanner.nextDouble();
		
		area = width * height;
		
		System.out.println("The area is: " + area + "cm2");
		
		scanner.close();

	}

}
