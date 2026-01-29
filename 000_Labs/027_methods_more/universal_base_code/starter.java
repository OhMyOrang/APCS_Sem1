/*
 *	Author:Evan Fullerton
 *  Date:10/22 
*/

import pkg.*;
import java.util.*;
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		int fortnite = 100;
		String sigmasigmaonthewall = "";
		BankAccount thethethre = new BankAccount();
		
		System.out.println("-- atm wowww --");
		
		while (fortnite != 1 && fortnite != 2 && fortnite != 3) {
			System.out.println("1. blank account\n2. owner\n3. owner and deposit");
			fortnite = sc.nextInt();
			sc.nextLine();
		
		if (fortnite == 2) {
			System.out.println("add owner name");
			thethethre.addOwner(sc.nextLine());
		} else if (fortnite == 3) {
			System.out.println("add owneer name");
			thethethre.addOwner(sc.nextLine());
			System.out.println("initial deposit");
			thethethre.addFunds(sc.nextDouble());
			sc.nextLine();
		} else {
			System.out.print("yeah yeah smarty pants");
			System.exit(0);
		}
		System.out.println("wowzers i made an account");
		thethethre.displayAccountInfo();
		
		System.out.println("wanna see balance? (even though i just showed you ^^^^^^)");
		sigmasigmaonthewall = sc.nextLine();
		if (sigmasigmaonthewall.equals("Yes") || sigmasigmaonthewall.equals("yes")) {
			System.out.print("balance: ");
			thethethre.checkBalance();
		} else if (sigmasigmaonthewall.equals("No") || sigmasigmaonthewall.equals("no")) {
			System.out.print("okie bye bye");
		} else {
			System.out.print("yeah yeah smarty pants");
		}
		
	}
}
}