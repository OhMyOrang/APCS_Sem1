/*
 *	Author:Evan Fullerton 
 *  Date: 10/29
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		// BaseClass test = new BaseClass();
		String arr [] = new String[10];
		
		arr[0] = "Baby shark, doo, doo, doo, doo, doo, doo.";
		arr[1] = "Baby shark, doo, doo, doo, doo, doo, doo.";
		arr[2] = "Baby shark, doo, doo, doo, doo, doo, doo.";
		arr[3] = "Baby shark!";
		arr[4] = "Mommy shark, doo, doo, doo, doo, doo, doo.";
		arr[5] = "Mommy shark, doo, doo, doo, doo, doo, doo.";
		arr[6] = "Mommy shark, doo, doo, doo, doo, doo, doo.";
		arr[7] = "Mommy shark!";
		arr[8] = "Daddy shark, doo, doo, doo, doo, doo, doo.";
		arr[9] = "Daddy shark, doo, doo, doo, doo, doo, doo.";
		
		int chugjugwithyou = 0;
		while (chugjugwithyou <= 9){
			System.out.println(arr[chugjugwithyou]);
			chugjugwithyou ++;
		}
	}
}
