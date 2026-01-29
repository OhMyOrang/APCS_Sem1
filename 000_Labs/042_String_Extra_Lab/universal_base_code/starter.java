/*
 *	Author:Evan Fullerton
 *  Date:12/9
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		// BaseClass test = new BaseClass();
		Scanner sc = new Scanner(System.in);
		String newJoe = "";
		int john = 0;
		System.out.println("Enter a sentence");
		String joe = sc.nextLine();
		
		while(joe.indexOf(" ")==-1){
			System.out.println("Gang this kinda needs multiple words to work");
			joe = sc.nextLine();
		}
		
		int timesSpace = 1;
		int spaceIndex = joe.indexOf(" ") + 1;
		while(joe.indexOf(" ", spaceIndex)!=-1){
			spaceIndex = joe.indexOf(" ", spaceIndex) + 1;
			timesSpace ++;
		}
		
		for(int i=0;i<=timesSpace;i++){
			if(joe.lastIndexOf(" ")==-1){
				newJoe = newJoe + " " + joe;
				break;
			}
			
			newJoe = newJoe + joe.substring(joe.lastIndexOf(" "));
			joe = joe.substring(0, joe.lastIndexOf(" "));
		}
		
		System.out.print(newJoe.substring(1));
	}
}
