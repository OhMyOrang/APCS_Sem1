/*
 *	Author:Evan Fullerton
 *  Date: 12/12
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		// BaseClass test = new BaseClass();
		Scanner sc = new Scanner(System.in);
		
		System.out.print("symbol: ");
		String symbol = sc.nextLine();
		System.out.print("width: ");
		int width = sc.nextInt();
		System.out.print("height: ");
		int height = sc.nextInt();

		for(int i=0;i<height;i++){
			for(int j=0;j<width;j++){
				System.out.print(symbol + " ");
			}
			System.out.println();
		}
	}
}
