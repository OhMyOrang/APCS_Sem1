/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Please enter your first number: ");
		int ono = sc.nextInt();
		System.out.print("Please enter your second number: ");
		int seco = sc.nextInt();
		System.out.print("Please enter your third number: ");
		int thiro = sc.nextInt();
		
		if(ono>seco && ono>thiro){
			System.out.println("Your first number is the largest of the three!");
			System.out.println("The number was " + ono + ".");
		}
		if(seco>ono && seco>thiro){
			System.out.println("Your second number is the largest of the three!");
			System.out.println("The number was " + seco + ".");
		}
		if(thiro>ono && thiro>seco){
			System.out.println("Your third number is the largest of the three!");
			System.out.println("The number was " + thiro + ".");
		}
		
		if(ono<seco && ono<thiro){
			System.out.println("Your first number is the smallest of the three!");
			System.out.println("The number was " + ono + ".");
		}
		if(seco<ono && seco<thiro){
			System.out.println("Your second number is the smallest of the three!");
			System.out.println("The number was " + seco + ".");
		}
		if(thiro<ono && thiro<seco){
			System.out.println("Your third number is the smallest of the three!");
			System.out.println("The number was " + thiro + ".");
		}
		
	}
}
