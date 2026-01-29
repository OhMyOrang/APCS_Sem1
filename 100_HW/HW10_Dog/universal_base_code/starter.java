/*
 *	Author:Evan Fullerton
 *  Date:10/28
 *	Collaborator(s): 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		
		System.out.println("dog name?");
		Dog gerald = new Dog(sc.nextLine());
		System.out.println("how old " + gerald.getName() + "?");
		gerald.setAge(sc.nextInt());
		
		System.out.println(gerald.getName() + " is a " + gerald.getBreed() + " that is " + gerald.getAge() + " years old");
		
		Dog labubu = new Dog("labubu", "scourge on this planet");
		System.out.println(labubu.getName() + " is a " + labubu.getBreed() + " that is " + labubu.getAge() + " years old");
		
		boolean geraldmimimimimi = gerald.isSleeping();
		boolean labububububububu = labubu.isSleeping();
		
		if (geraldmimimimimi && labububububububu){
			System.out.println(gerald.getName() + " sleepin");
			System.out.println(labubu.getName() + " also sleepin");
		} else if (geraldmimimimimi){
			System.out.println(gerald.getName() + " sleepin");
			System.out.println(labubu.getName() + " awake");
		}
		
		if (!geraldmimimimimi){
			gerald.bark();
			System.out.println(labubu.getName() + " hears " + gerald.getName());
			labubu.bark();
		}

	}
}
