/*
 *	Author:Evan Fullerton
 *  Date:10/21
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		System.out.print("Input number, we'll give all primes until that number: ");
		int optimus = sc.nextInt();
		printPrimes(optimus);
	}
	public static boolean checkPrime(int optimus) {
		int loop = 2;
		while (loop != optimus) {
			if (optimus % loop == 0) {
				return false;
			} else {
				loop ++;
			}
		}
		return true;
	}
	public static void printPrimes(int gerald) {
		int loop = 1;
		while (loop != gerald) {
			if (checkPrime(gerald - loop)) {
				System.out.println(gerald - loop);
			}
			loop ++;
		}
	}
}
