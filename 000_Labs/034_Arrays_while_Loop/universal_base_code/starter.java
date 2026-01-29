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
		int arr [] = new int[1000];
		int i = 0;
		while (i <= 999){
			arr[i] = (int)(Math.random()*1000+1);
			i++;
		}
		i = 0;
		while (i <= 999){
			System.out.println(arr[i]);
			i++;
		}


		
	}
}
