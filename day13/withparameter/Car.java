package com.day13.withparameter;

//BLC
class CarDemo
{
	String carBrand;
	String carColor;
	double carCost;
	
	public void setCarDetails(String brand, String color, double cost )
	{
		carBrand = brand;
		carColor = color;
		carCost = cost;
	}
	
	public void getCarInfo()
	{
		System.out.println("Name Of the car brand : "+carBrand);
		System.out.println("color Of the car : "+carColor);
		System.out.println("cost Of the car : "+carCost);
	}
}

//ELC

public class Car {

	public static void main(String[] args) 
	{
		CarDemo car1 =new CarDemo();
		car1.setCarDetails("Ford Mustang", "black", 2300000);
		car1.getCarInfo();
	}
}
