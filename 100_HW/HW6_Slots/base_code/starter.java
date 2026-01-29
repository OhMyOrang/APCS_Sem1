/*
 *	Author:Evan Fullerton
 *  Date:10/2/25
 * 	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		
		int moneh = 100;
		while (true){
			if (moneh == 0) {
				break;
			}
			System.out.print("want play: ");
			String play = sc.nextLine();
		
			if (play.equals("y") || play.equals("Y") || play.equals("yes") || play.equals("Yes")){
				moneh = lotto(moneh);
			} else if (play.equals("n") || play.equals("N") || play.equals("no") || play.equals("No")) {
				System.out.print("okie bye bye, you still have $" + moneh);
				break;
			} else {
				System.out.println("what");
			}
		
		}
	}
	public static int lotto(int moneh){
		Scanner sc = new Scanner(System.in);
		
		int roll1 = (int)(Math.random()*10)+1;
		int roll2 = (int)(Math.random()*10)+1;
		int roll3 = (int)(Math.random()*10)+1;
			
		System.out.print("you have $100. how much wager: ");
		int wager = sc.nextInt();
		while (wager > moneh || wager<=0) { 
			System.out.println("cant do that");
			System.out.print("how much wager: ");
			wager = sc.nextInt();
		}
		moneh -= wager;
		
		System.out.println("-------------");
		System.out.println("| " + roll1 + " | " + roll2 + " | " + roll3 + " |");
		System.out.println("-------------");
		
		if (roll1 == roll2 && roll2 == roll3) {
			wager = wager*3;
			System.out.println("won, wager tripled");
		} else if ((roll1 == roll2 && roll2 != roll3) || (roll1 != roll2 && roll2 == roll3) || (roll1 == roll3 && roll1 != roll2 && roll2 != roll3)) {
			wager = wager*2;
			System.out.println("won, wager doubled");
		} else {
			wager = 0;
			System.out.println("damn you lost");
		}
		moneh += wager;
		System.out.println("you now have $" + moneh);
			
		return moneh;
	}
	
}
