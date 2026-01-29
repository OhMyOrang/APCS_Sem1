/*
 *	Author: Evan Fullerton
 *  Date: 10/22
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
		owner = "unknown";
		accNum = nextAccNum;
		nextAccNum ++;
		balance = 0;
		isActive = true;
	}
	public BankAccount(String name) {
		owner = name;
		accNum = nextAccNum;
		nextAccNum ++;
		balance = 0;
		isActive = true;
	}
	public BankAccount(String name, double b) {
		owner = name;
		accNum = nextAccNum;
		nextAccNum ++;
		balance = b;
		isActive = true;
	}

	// -------METHODS-------
	public void addOwner(String a) {
		owner = a;
	}
	public void addFunds(double a) {
		balance = a;
	}
	public void checkBalance() {
		System.out.println(balance);
	}
	public void displayAccountInfo() {
		System.out.println("owner: " + owner);
		System.out.println("account number: " + accNum);
		System.out.println("balance: " + balance);
		System.out.println("active?: " + isActive);
	}
}