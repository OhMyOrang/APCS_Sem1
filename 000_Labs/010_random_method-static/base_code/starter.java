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
		int max = 9;
		int min = 0;
		int rando = (int)(Math.random()*(max-min+1)+ min);
		System.out.println("A number between 0 - 9: " + rando);
		
		max = 100;
		min = 1;
		rando = (int)(Math.random()*(max-min+1)+min);
		System.out.println("A number between 1-100: " + rando);
		
		double max2 = 3.5;
		double min2 = 2.5;
		double rando2 = (Math.random()*(max2-min2)+min2);
		System.out.println("A double between 2.5 - 3.5: " + rando2);
		
		max2 = 589;
		min2 = 14;
		rando2 = (Math.random()*(max2-min2)+min2);
		System.out.println("A double between 14 - 589: " + rando2);
	}
}
