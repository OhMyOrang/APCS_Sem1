/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.*;

public class BankAccount {
	// -------GLOBAL VARIABLES-------
	private String owner;
	private int accNum;
	private double balance;
	private boolean isActive;
	private static int nextAccNum = (int)(Math.random()*950+50);

	// -------CONSTRUCTORS-------
	
	public BankAccount() {
		owner = "";
		accNum = nextAccNum;
		balance = 0;
		isActive = true;
	}
	public BankAccount(String name) {
		owner = name;
		accNum = nextAccNum;
		balance = 0;
		isActive = true;
	}
	public BankAccount(String name, double b) {
		owner = name;
		accNum = nextAccNum;
		balance = balance;
		isActive = true;
	}

	// -------METHODS-------

}