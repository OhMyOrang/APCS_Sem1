/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		int rando = (int)(Math.random()*(1000)+1);
		int user = 0;
		
		
		while (true){
			System.out.print("Please enter a number between 1 and 1000: ");
			user = sc.nextInt();
			
			if (user == rando){
				System.out.print("You got the number!!! Congrats!");
				break;
			} else if (user > rando){
				System.out.println("Your number was too high, guess again.");
			} else {
				System.out.println("Your number was too low, guess again.");
			}
		}


		
	}
}
