package Bro_Code;

import java.util.Scanner;

public class if_statements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		
		String name;
		int age;
		

		System.out.print("Enter your name: ");
		name = scanner.nextLine();
		
		System.out.print("Enter your age: ");
		age = scanner.nextInt();
		
		//Naming;
		if(name.isEmpty()) {
			System.out.println("No name! 🙄");
		}
		// [To get a Emoji press win + ;]
		else {
			System.out.println("Hello " + name +"!");
		}
		
		
		//Aging;
		if(age>65) {
			System.out.println("You are a senior!");
		}
		else if(age>=18){
			System.out.println("You are an adult!");
		}
		else if(age<18) {
			System.out.println("You are child!");
		}
		else if(age==0) {
			System.out.println("You are baby!");
		}
		else {
			System.out.println("You are not born!");
		}
		
		scanner.close();
	}
}
