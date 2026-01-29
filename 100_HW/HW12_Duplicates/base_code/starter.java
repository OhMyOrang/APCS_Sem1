/*
 *	Author:Evan Fullerton
 *  Date:11/10
 * 	Collaborator(s): 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		int[] arr = new int[20];
		
		for (int i = 0; i < arr.length; i++){
			arr[i] = (int)(Math.random()*10)+1;
		}
		
		int target = (int)(Math.random()*10)+1;
		System.out.println("target is " + target);
		int dupes = 0;
		
		for (int i = 0; i < arr.length; i++){
			if (arr[i] == target){
				dupes ++;
				System.out.println("dupe at index " + i);
			}
		}
		System.out.println("total duplicates is " + dupes);
		System.out.println("looking for 2 in a row (go dodgers)");
		
		for (int i = 0; i+1 < arr.length; i+=2){
			if (arr[i]==arr[i+1]){
				System.out.println("duplicates at " + i + " and " + (i+1) +", number is " + arr[i]);
			}
		}
	}
}
