/*
 *	Author:Evan Fullerton
 *  Date:9/9
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	
	System.out.print("Please enter a number: ");
	int integ = sc.nextInt();
	System.out.println("Here are the next 5 numbers of!");
	System.out.println(integ + ", " + (integ + 1) + ", " + (integ + 2) + ", " + (integ + 3) + ", " + (integ + 4) + ", " + (integ + 5));
	
	System.out.println("Here are the next 5 multiples of " + integ + "!");
	System.out.println(integ + ", " + (integ * 2) + ", " + (integ * 3) + ", " + (integ * 4) + ", " + (integ * 5) + ", " + (integ * 6));
	
	System.out.println("Here is " + integ + " divided by 100!");
	System.out.println(integ/100.0);
	
	System.out.println("Here is " + integ + " divided by 10!");
	System.out.println(integ/10.0);
	}
}
