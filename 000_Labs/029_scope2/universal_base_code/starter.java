/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Donkey donkey = new Donkey();
		Ogre shrek = new Ogre();
		System.out.print(shrek.name);
		if(shrek.isUgly()){
			System.out.println(shrek.name + " IS UGLY!");
		}
		// System.out.println(statement);
		donkey.interact(shrek.getName());
		int i = 0;
		for(i = 0; i < 5; i++){
			shrek.interact(donkey.getName());
		}
		System.out.println("That printed out " + i + " times");

	}
}
