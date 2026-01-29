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
		System.out.print("rows: ");
		int row = sc.nextInt();
		System.out.print("columns: ");
		int column = sc.nextInt();
		int[][] arr = new int[row][column];
		
		for(int y=0;y<arr.length;y++){
			for(int x=0;x<arr[0].length;x++){
				arr[y][x] = (int)(Math.random()*10+1);
			}
		}
		
		System.out.print("what row to get average of: ");
		int rowCheck = sc.nextInt();
		System.out.print("the row average is " + rowAvg(rowCheck, arr));
		
	}
	
	public static int rowAvg(int rowCheck, int[][] arr){
		int avg = 0;
		for(int x=0;x<arr[0].length;x++){
			avg += arr[rowCheck][x];
		}
		return avg/arr[0].length;
	}
}
