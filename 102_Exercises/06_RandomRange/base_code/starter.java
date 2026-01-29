/*
 *	Author:Evan Fullerton
 *  Date:9/16
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter 2 numbers to create a range for your random number\nPlease enter an integer: ");
		int john = sc.nextInt();
		System.out.print("Please enter another integer (bigger than the first): ");
		int johnny = sc.nextInt();
		while (john>=johnny){
			System.out.print("Your second integer is greater than the first, please re-enter another integer: ");
			johnny = sc.nextInt();
		}
		
		System.out.println("\nYour range is " + john + " to " + johnny + ".");
		System.out.println("Here are 5 numbers generated in that range.");
		
		int rando = (int)(Math.random()*(johnny-john+1)+john);
		System.out.print(rando + ", ");
		
		rando = (int)(Math.random()*(johnny-john+1)+john);
		System.out.print(rando + ", ");
		
		rando = (int)(Math.random()*(johnny-john+1)+john);
		System.out.print(rando + ", ");
		
		rando = (int)(Math.random()*(johnny-john+1)+john);
		System.out.print(rando + ", ");
		
		rando = (int)(Math.random()*(johnny-john+1)+john);
		System.out.print(rando);
	}
}
