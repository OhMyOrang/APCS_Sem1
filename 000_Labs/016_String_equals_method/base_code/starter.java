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
		}
}
