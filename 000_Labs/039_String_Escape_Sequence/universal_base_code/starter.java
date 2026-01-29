/*
 *	Author:Evan Fullerton
 *  Date: 11/13
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		// BaseClass test = new BaseClass();
		Scanner sc = new Scanner(System.in);
		System.out.println("Count to ten please.");
		int x = 0;
		
		for(int i=0;i<10;i++){
			x = sc.nextInt();
			while (x!=i+1){
				System.out.println("OMGOMGMOMGOMGOMGOMGOMG DID GANG REALLY SAY \"" + x + "\" INSTEAD OF " + (i+1) + "???");
				x = sc.nextInt();
			}
			if (x==7){
				System.out.println("HAHHAHAHAAHAHHAAHHAH\nBRO RLLY WLLY RWLKRWLOIJOIJ");
				for(int j=0;j<7;j++){
					System.out.println("\"" + (x-1) + x +"\"");
				}
				System.out.println("     \\                    /");
				System.out.println("        \\              /");
				System.out.println("           \\        /");
				System.out.println("           /        \\");
				System.out.println("        /              \\");
				System.out.println("     /                    \\");
				System.out.println("  ____________________________");
				System.out.println("  \\                          /");
				System.out.println("   \\                        /");
				System.out.println("     \\                    /");
				System.out.println("        \\______________/");
				
			}
		}


		
	}
}
/*
     \                    /
        \              /
           \        /
           /        \
        /              \
     /                    \


  ____________________________
  \                          /
   \                        /
     \                    /
        \______________/
*/