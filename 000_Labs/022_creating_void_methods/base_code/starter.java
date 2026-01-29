/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		System.out.println("Write a sentence!");
		String user = sc.nextLine();
		
		System.out.println("Write a sentence!");
		String usera = sc.nextLine();
		
		
		System.out.println("\nThis is using the methods!");
		toString(user);
		toStringCombined(user, usera);
	}
	public static void toString(String a){
		System.out.println(a);
	}
	
	public static void toStringCombined(String a, String b){
		System.out.print(a + " " + b);
	}
}
