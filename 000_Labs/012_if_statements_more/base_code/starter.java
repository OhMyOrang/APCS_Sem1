/*
 *	Author:  Evan Fullerton
 *  Date: 9/3/25
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Please input your first number: ");
		int joe = sc.nextInt();
		System.out.print("Please input your second number: ");
		int chair = sc.nextInt();
		if(joe!=chair){
			System.out.print("Your numbers are different!");
		}
		
	}
}
