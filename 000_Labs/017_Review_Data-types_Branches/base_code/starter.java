/*
 *	Author:  Evan Fullerton
 *  Date: 9/15
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		int moneh = 20;
		
		System.out.println("What is your name?");
		String name = sc.nextLine();
		
		System.out.println("What is your title?");
		String title = sc.nextLine();
		
		System.out.println("Would you like to be a Wizard, Warrior, or Rogue?"); 
		
		String uplay = sc.nextLine();
		System.out.println(uplay);
		
		if (uplay.equals("Wizard") || uplay.equals("wizard")){
			System.out.print("You have chosen the Wizard! Excelsior!");
		} else if (uplay.equals("Warrior") || uplay.equals("warrior")){
			System.out.print("You have chosen the Warrior! For honor!");
		} else if (uplay.equals("Rogue") || uplay.equals("rogue")){
			System.out.print("You have chosen the Rogue! How cunning!");
		} else{
			System.out.print("You've decided not to choose a role. Rerun program.");
		} 
		
		System.out.println("You have 20 skill points to spend in the following: Strength, Dexterity, Intelligence, and Charisma. Spend them wisely.");
		
		System.out.print("Strength (1-10): ");
		int strg = sc.nextInt();
		if (strg > moneh){
			System.out.print("Please input a smaller value. Strength (1-10): ");
			strg = sc.nextInt();
		}
		moneh -= strg;
		System.out.println("You have " + moneh + " left to spend.");
		
		System.out.print("Dexterity (1-10): ");
		int dex = sc.nextInt();
		if (dex > moneh){
			System.out.print("Please input a smaller value. Dexterity (1-10): ");
			dex = sc.nextInt();
		}
		moneh -= dex;
		System.out.println("You have " + moneh + " left to spend.");
		
		System.out.print("Intelligence (1-10): ");
		int intel = sc.nextInt();
		if (intel > moneh){
			System.out.print("Please input a smaller value. Intelligence (1-10): ");
			intel = sc.nextInt();
		}
		moneh -= intel;
		System.out.println("You have " + moneh + " left to spend.");
		
		System.out.print("Charisma (1-10): ");
		int chari = sc.nextInt();
		if (chari > moneh){
			System.out.print("Please input a smaller value. Charisma (1-10): ");
			chari = sc.nextInt();
		}
		moneh -= chari;
		
		System.out.println("\n--------------------------------------------------");
		
		System.out.println("You are " + name + ", the " + title + " of CVHS.");
		System.out.println("You're a " + uplay + " with the following stats!");
		System.out.println("Strength - " + strg);
		System.out.println("Dexterity - " + dex);
		System.out.println("Intelligence - " + intel);
		System.out.println("Charisma - " + chari + "\n");
		System.out.println("Good luck on your quest " + name + "!");
		
	}
}
