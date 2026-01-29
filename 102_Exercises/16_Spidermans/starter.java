/*
	Author:Evan Fullerton
	Date:10/27
	Collaborator(s):
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Spiderman maguire = new Spiderman("Tobey Maguire", 48, "Green Goblin");
		System.out.println(maguire.getActor() + " " + maguire.getAge() + " " + maguire.getVillain());
		
		Spiderman garfield = new Spiderman("Andrew Garfield", 40, "Electro");
		System.out.println(garfield.getActor() + " " + garfield.getAge() + " " + garfield.getVillain());
		
		Spiderman holland = new Spiderman("Tom Holland");
		holland.setAge(27);
		holland.setVillain("Vulture");
		System.out.println(holland.getActor() + " " + holland.getAge() + " " + holland.getVillain());
		
		Spiderman gerald = new Spiderman();
		gerald.setActor("Gerald Yap");
		gerald.setAge(67);
		gerald.setVillain("Utah");
		System.out.println(gerald.getActor() + " " + gerald.getAge() + " " + gerald.getVillain());
	}
}
