package Week_3;

import java.util.Scanner;

abstract class Employee{
	protected int empId;
	protected String empName;
	
	public Employee(int empId, String empName) {
		super();
		this.empId = empId;
		this.empName = empName;
	}
	abstract void inputDetail();
	abstract double calculateSalary();
	
	public void displayInfo() {
		System.out.println("-----------Employee Detail----------");
		System.out.println("Employee Id: " +empId);
		System.out.println("Employee Name: "+empName);
	}
}

class PermanentEmployee extends Employee{
	public PermanentEmployee(int empId, String empName) {
		super(empId, empName);
		// TODO Auto-generated constructor stub
	}

	private double basicSalary,allowance;
	
	@Override
	public void inputDetail() {
		Scanner ins = new Scanner(System.in);
		System.out.println("Enter Basic Salary: $");
		basicSalary = ins.nextDouble();
		System.out.println("Enter Allowance: $");
		allowance = ins.nextDouble();
		
	}
	

	@Override
	double calculateSalary() {
		return basicSalary+allowance;
	}
	
	
}

class VisitingEmployee extends Employee{

	public VisitingEmployee(int empId, String empName) {
		super(empId, empName);
		
	}
	
	private int workedHours;
	private double hourlyRate;
	
	@Override
	public void inputDetail() {
		Scanner ins = new Scanner(System.in);
		System.out.println("Enter Basic Hourly Rate: $");
		hourlyRate = ins.nextDouble();
		System.out.println("Enter Worked Hours: $");
		workedHours = ins.nextInt();
		
	}
	

	@Override
	double calculateSalary() {
		return hourlyRate*workedHours;
	}
	
	
}

public class EmployeeEx {
	public static void main(String[] args) {
		Scanner ins = new Scanner(System.in);
		Employee Pemployee = new PermanentEmployee(0, "");
		Employee Vemployee = new VisitingEmployee(0, "");
		char op;
		do {
			System.out.println("Select Employee Type");
			System.out.println("1.Permanent Employee");
			System.out.println("2.Visiting Employee");
			System.out.println("Enter your choice: ");
			int choice = ins.nextInt();
			switch(choice) {
			case 1:
				System.out.println("Enter Employee Id: ");
				int id = ins.nextInt();
				System.out.println("Enter Employee Name: ");
				String name = ins.next();
				Pemployee.empId = id;
				Pemployee.empName = name;
				Pemployee.inputDetail();
				double salary = Pemployee.calculateSalary();
				System.out.println("Calculated Salary: "+salary);
				break;
			case 2:
				System.out.println("Enter Employee Id: ");
				int vid = ins.nextInt();
				System.out.println("Enter Employee Name: ");
				String vname = ins.next();
				Vemployee.empId = vid;
				Vemployee.empName = vname;
				Vemployee.inputDetail();
				double vsalary = Vemployee.calculateSalary();
				System.out.println("Calculated Salary: "+vsalary);
				break;
			default:
				System.out.println("Invalid Choice. Try again!");
			}
			System.out.println("Do you want to continue(y/n):");
			op = ins.next().charAt(0);
		}while(op == 'y' || op == 'Y');
		
	}
}
