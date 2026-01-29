/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		
		double joe = sc.nextDouble(15);
		System.out.print(joe);
		
		System.out.print("\nFirst name: ");
		String name = sc.nextLine();
		
		System.out.print("\nAge: ");
		int age = sc.nextInt();
		sc.nextLine();
		System.out.print("\nBirthday month (#): ");
		int bmonth = sc.nextInt();
		
		System.out.print("\nBirthday day (#): ");
		int bday = sc.nextInt();
		
		System.out.print("\nBirthday year (#): ");
		int byear = sc.nextInt();
		
		System.out.print("If you have $1 and 2 quarters, how many cents do you have? ");
		int moneh = sc.nextInt();
		
		System.out.println("\nYou are " + name + ", " + age + " years old, having been born on " + bmonth + "/" + bday + "/" + byear);
		System.out.print("\n\n\nYou also have a staggering ¢" + moneh + ".");
	}
}
