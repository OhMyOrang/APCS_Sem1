/*
 *	Author:Evan Fullerton
 *  Date: 10/24
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static String randName(){
		int rand = (int)(Math.random()*7);
		// System.out.println(rand);
		switch(rand){
			case 0: return "Dopey"; 
			case 1: return "Bashful";
			case 2: return "Grumpy";
			case 3: return "Sleepy";
			case 4: return "Sneezy";
			case 5: return "Happy";
			case 6: return "Doc";
            default: return "Happy";
		}
	}

	public static void main(String args[]) {
		// Your code goes below here
		int yoaredeeznamesthesame = 0;
		PooleDwarf いち = new PooleDwarf(randName());
		PooleDwarf に = new PooleDwarf(randName());
		PooleDwarf さん = new PooleDwarf(randName());
		PooleDwarf し = new PooleDwarf(randName());
		PooleDwarf ご = new PooleDwarf(randName());
		PooleDwarf ろく = new PooleDwarf(randName());
		PooleDwarf しち = new PooleDwarf(randName());
		
		System.out.println("name: " + いち.getName());
		
		yoaredeeznamesthesame+=いち.isSameName(に.getName()) ? 1 : 0;
		yoaredeeznamesthesame+=いち.isSameName(さん.getName()) ? 1 : 0;
		yoaredeeznamesthesame+=いち.isSameName(し.getName()) ? 1 : 0;
		yoaredeeznamesthesame+=いち.isSameName(ご.getName()) ? 1 : 0;
		yoaredeeznamesthesame+=いち.isSameName(ろく.getName())?1:0;
		yoaredeeznamesthesame+=いち.isSameName(しち.getName())?1:0;
		System.out.print("duplicates: " + yoaredeeznamesthesame);
	}
}
