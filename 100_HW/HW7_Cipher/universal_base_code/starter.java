/*
 *	Author:Evan Fullerton
 *  Date:10/6/25
 *	Collaborator(s):
*/

import pkg.*;
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		int what = sc.nextInt();
		sc.nextLine(); //to clear cache
		String enco = sc.nextLine();
		
		if (what == 1) { 
			System.out.print(Cipher.encode(enco));
		} else {
			while (true) {
				int peele = sc.nextInt();
				System.out.println(Cipher.keyedEncode(enco, peele));
		}}
	}
}
