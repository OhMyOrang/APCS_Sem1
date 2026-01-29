/*
 *	Author:Evan Fullerton
 *  Date:10/21
 * 	Collaborator(s):
*/
import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		// Employee michael = new Employee();
		// michael.employeeToString();
		Employee dwight = new Employee(1987, "Dwight", "Schrute", 4416.66);
		Employee jim = new Employee(2474, "Jim", "Halpert", 4416.66);
		Employee pam = new Employee(2011, "Pam", "Beesly", 2250);
		
		Employee gerald = new Employee(6741, "James Gerald", "Yap", 6741);
		
		dwight.raiseSalary(60);
		jim.raiseSalary(70);
		pam.raiseSalary(40);
		gerald.raiseSalary(10);
		
		dwight.employeeToString();
		System.out.println("^ Employee Annual Salary: " + dwight.getAnnualSalary());
		
		jim.employeeToString();
		System.out.println("^ Employee Annual Salary: " + jim.getAnnualSalary());
		
		pam.employeeToString();
		System.out.println("^ Employee Annual Salary: " + pam.getAnnualSalary());
		
		gerald.employeeToString();
		System.out.println("^ Employee Annual Salary: " + gerald.getAnnualSalary());
	}
}
