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
		int[] arr = new int[(int)(Math.random()*149)+52];
		int i = 0;
		while (i<arr.length) {
			arr[i] = (int)(Math.random()*100)+1;
			// System.out.println("arr "+i+ " - "+ arr[i]);
			i++;
		}
		System.out.println("There are " + (arr.length) + " elements");
		
		int min = 200;
		int max = 0;
		int avg = 0;
		
		for (int j = 0; j < arr.length; j++) {
			if (arr[j] > max) {
				// System.out.println("arr " + j + " - " + arr[j]);
				max = arr[j];
			}
		}
		
		for (int j = 0; j < arr.length; j++) {
			if (arr[j] < min) {
				// System.out.println("arr " + j + " - " + arr[j]);
				min = arr[j];
			}
		}
		
		for (int j = 0; j < arr.length; j++) {
			avg += arr[j];
		}
		
		System.out.println("The max is " + max);
		System.out.println("The min is " + min);
		System.out.println("The avg is " + avg/arr.length);
	}
}
