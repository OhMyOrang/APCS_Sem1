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
	
	public void checkBalance() {
		System.out.println(balance);
	}
	public void displayAccountInfo() {
		System.out.println("---");
		System.out.println("owner: " + owner);
		System.out.println("account number: " + accNum);
		System.out.println("balance: $" + balance);
		System.out.println("active?: " + isActive);
	}
	public String getOwner() {
		return owner;
	}
	public void setOwner(String a) {
		owner = a;
	}
	public double getBalance() {
		return balance;
	}
	public void closeAccount() {
		System.out.println("closed account");
		isActive = false;
	}
	public boolean isActive() {
		return isActive;
	}
	public void deposit(double a) {
		if (isActive == true) {
			balance = a;
			System.out.println(balance);
		} else {
			System.out.println("error - account inactive");
		}
	}
	public void withdraw(double a) {
		if (a <= balance && isActive == true) {
			balance -= a;
			System.out.println("withdrew " + a);
		} else {
			System.out.println("error");
		}
	}
}