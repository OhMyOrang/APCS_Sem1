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
		int [][] arr = new int[5][3];
		
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr[0].length;j++){
				arr[i][j] = (int)(Math.random()*10+1);

			}
		}
		
		double avg = 0;
		
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr[0].length;j++){
				avg += arr[i][j];
			}
		}
		avg = avg/(5*3);
		System.out.print(avg);
	}
}
