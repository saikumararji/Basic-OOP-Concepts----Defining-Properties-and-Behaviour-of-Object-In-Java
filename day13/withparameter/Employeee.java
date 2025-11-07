package com.day13.withparameter;

//BLC
class EmployeeDemo
{
	int employeeId;
	String employeeName;
	double employeeSalary;
	
	public void setEmployeeData(int id, String name, double salary)
	{
		employeeId = id;
		employeeName = name;
		employeeSalary = salary;
	}
	
	public void getEmployeeData() 
	{
		System.out.println("employee Id is : "+employeeId);
		System.out.println("employee Name is : "+employeeName);
		System.out.println("Employee Salary is : "+employeeSalary);
	}
}

//ELC
public class Employeee
{
	public static void main(String[] args)
	{
		EmployeeDemo jonny= new EmployeeDemo();
		
		jonny.setEmployeeData(69, "jonny Bhai", 69000);
		jonny.getEmployeeData();
	}
	
}

