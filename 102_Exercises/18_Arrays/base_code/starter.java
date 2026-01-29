/*
 *	Author:Evan Fullerton
 *  Date:11/6
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		 int[] arr = new int[1001];
		 int i = 1;
		 arr[0] = 3;
		 System.out.print(arr[0] + ", ");
		 
		 while (i <= 1000) {
		 	arr[i] = arr[i-1] + 3;
		 	System.out.print(arr[i] + ", ");
		 	i ++;
		 }
		 
		 System.out.println("\n--------------");
		 i = 0;
		 int val = 1000;
		 
		 while (i <= 1000) {
		 	arr[i] = val;
		 	System.out.print(arr[i] + ", ");
		 	i ++;
		 	val --;
		 }
	}
}
