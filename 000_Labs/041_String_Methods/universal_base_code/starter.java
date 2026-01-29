/*
 *	Author:Evan Fullerton
 *  Date: 12/3
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		// BaseClass test = new BaseClass();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a first and last name");
		String the = sc.nextLine();
		int spaceIndex = the.indexOf(" ");
		
		while(spaceIndex == -1){
			System.out.println("input has no space :sad face:");
			the = sc.nextLine();
			spaceIndex = the.indexOf(" ");
		}
		
		System.out.println(the.substring(spaceIndex+1));
	}
}
