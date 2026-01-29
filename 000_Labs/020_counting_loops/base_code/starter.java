/*
 *	Author:  Evan Fullerton
 *  Date: 9/30/25
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		System.out.print("Please enter your name: ");
		String name = sc.nextLine();
		System.out.print("Please enter an integer: ");
		int numbero = sc.nextInt();
		int count = 0;
		
		while (count != numbero) {
			System.out.println((count+1) + ". " + name);
			count += 1;
		}


		
	}
}
