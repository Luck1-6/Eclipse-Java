package Bro_Code;

import java.util.Scanner;

public class Mad_lib_game {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
		
		String noun;
		String adj1;
		String adj2;
		String verb;
		
		System.out.print("Enter the noun (name): ");
		noun = scanner.nextLine();
		
		System.out.print("Enter the adjective (type): ");
		adj1 = scanner.nextLine();
		
		System.out.print("Enter the adjective: ");
		adj2 = scanner.nextLine();
		
		System.out.print("Enter the verb (action): ");
		verb = scanner.nextLine();
		
		System.out.println("My name is: " + noun);
		System.out.println("I love " + adj1 + " days");
		System.out.println("My dream is to see the " + adj2 + " Singapore of the world");
		System.out.println("I can " + verb + " once i have sufficient money");
		
		scanner.close();

	}

}
