/*
 *	Author:Evan Fullerton
 *  Date:9/9
 * 	Collaborator: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Please enter an integer:");
		int integ = sc.nextInt();
		
		System.out.print("Please enter another integer:");
		int integ1 = sc.nextInt();
		
		System.out.println("");
		
		if (integ%2 == 0) {
			System.out.println(integ + " is divisible by 2!");
		} else {
			System.out.println(integ + " is not divisible by 2!");
		}
		
		if (integ%3 == 0) {
			System.out.println(integ + " is divisible by 3!");
		} else if (integ%4 == 0) {
			System.out.print(integ + " is divisible by 4!");
		} else if (integ%5 == 0) {
			System.out.println(integ + " is divisible by 5!");
		} else {
			System.out.println(integ + " is not divisble by 3, 4, or 5!");
		}
		
		System.out.println("");
		
		if (integ1%2 == 0) {
			System.out.println(integ1 + " is divisible by 2!");
		} else {
			System.out.println(integ1 + " is not divisible by 2!");
		}
		
		if (integ1%3 == 0) {
			System.out.println(integ1 + " is divisible by 3!");
		} else if (integ1%4 == 0) {
			System.out.print(integ + " is divisible by 4!");
		} else if (integ1%5 == 0) {
			System.out.println(integ1 + " is divisible by 5!");
		} else {
			System.out.println(integ1 + " is not divisble by 3, 4, or 5!");
		}
	}
}
