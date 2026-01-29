/*
 *	Author:Evan Fullerton
 *  Date:9/16
 * 	Collaborator:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		
		int wgame = (int)(Math.random()*(3)+1);
		String game;
		String game1;
		String guess;
		String guess1;
		
		if (wgame == 1){
			game = new String("Roblox");
			game1 = new String("roblox");
			
			guess = new String("It's a children's mobile game!");
			guess1 = new String("Imagine a hub for many brainrot games!");
		} else if (wgame == 2){
			game = new String("Cello");
			game1 = new String("cello");
			
			guess = new String("It's a string instrument!");
			guess1 = new String("Kenji knows how to play it!");
		} else {
			game = new String("Potato");
			game1 = new String("potato");
			
			guess = new String("In a game, it's hot!");
			guess1 = new String("Tomato tomato!");
		}
		
		System.out.println("The goal of the game is to guess the word with two hints!");
		System.out.print(guess + "\nWhat is your guess? ");
		
		String uguess = sc.nextLine();
		
		if (uguess.equals(game) || uguess.equals(game1)) {
			System.out.print("You got it! Woo!");
		} else {
			System.out.print("You sadly didn't guess right, here's another hint!\n" + guess1);
			
			uguess = sc.nextLine();
			if (uguess.equals(game) || uguess.equals(game1)) {
				System.out.print("You got it! Woo!");
			} else {
				System.out.print("The answer was " + game + ", better luck next time!");
			}
		}
	}
}
