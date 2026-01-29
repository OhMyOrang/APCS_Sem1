/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		
		int max = 1000;
		int min = 1;
		int rando = (int)(Math.random()*(max-min+1)+min);
		
		System.out.print("Pick a numeber between 1 - 1000: ");
		int unum = sc.nextInt();
		
		if (unum == rando){
			System.out.print("Your number was the random number.");
		} else{
			System.out.print("Your number was not the random number. The number was " + rando + ".");
		}
	}
}
