/*
 *	Author:  Evan Fullerton
 *  Date: 10/1/25
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		
		System.out.println("What is your base number?");
		int bn = sc.nextInt();
		
		System.out.println("What is your exponent number?");
		int expo = sc.nextInt();
		
		System.out.print("Your answer is:" + pow(bn, expo));
	}
	
	public static int pow(int a, int b){
		int returno = 1;
		while (b != 0) {
			returno = returno*a;
			b -= 1;
		}
		return returno;
	}
}
