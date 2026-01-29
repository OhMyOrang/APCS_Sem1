/*
 *	Author:Evan Fullerton
 *  Date: 11/13
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Wizard[] potter = new Wizard[100];
		Warrior[] johnnyutah = new Warrior[100];
		
		for(int i=0;i<potter.length;i++){
			potter[i] = new Wizard();
			johnnyutah[i] = new Warrior();
		}
		int potti=0;
		int johni=0;
		while(potti<potter.length && johni<johnnyutah.length){
			potter[potti].attack(johnnyutah[johni]);
			if(johnnyutah[johni].isDead()){
				johni++;
				if(!(johni<johnnyutah.length)){
					break;
				}
			}
			johnnyutah[johni].attack(potter[potti]);
			if(potter[potti].isDead()){
				potti++;
			}
		}
		int remaining = 0;
		if(potter[99].isDead()){
			for(int i=johnnyutah.length-1;i>=0;i--){
				if (!johnnyutah[i].isDead()){
				remaining++;
			}
		}
		System.out.print("Warriors won with " + remaining);
		} else if(johnnyutah[99].isDead()){
			for(int i=potter.length-1;i>=0;i--){
				if (!potter[i].isDead()){
				remaining++;
			}
		}
		System.out.print("Wizards won with " + remaining);
		}
}
}
