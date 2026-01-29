/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		// BaseClass test = new BaseClass();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a word");
		String userInput = sc.nextLine();
		String[] arr = new String[userInput.length()];
		
		for(int i = 0; i < arr.length; i++){
			arr[i] = userInput.substring(i, i+1);
		}
		
		for(int i = 0; i < arr.length; i++){
			System.out.println(i + " - " + arr[i]);
		}


		
	}
}
