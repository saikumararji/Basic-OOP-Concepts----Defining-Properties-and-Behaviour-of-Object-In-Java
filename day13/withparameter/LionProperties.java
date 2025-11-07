package com.day13.withparameter;

//BLC
class Lion
{
	String lionName;
	String lionDesignation;
	String lioncolor;
	String lionWeapon;
	
	public void setLionDetails(String name, String designation, String color, String weapon)
	{
		lionName = name;
		lionDesignation = designation;
		lioncolor = color;
		lionWeapon = weapon;
	}
	
	public void getLionDetails()
	{
		System.out.println("Lion name is : "+lionName);
		System.out.println("Lion Designation is : "+lionDesignation);
		System.out.println("Lion color is : "+lioncolor);
		System.out.println("Lion weapon is : "+lionWeapon);
	}
}





//ELC
public class LionProperties 
{
	public static void main(String[] args) 
	{
		Lion mufasa = new Lion();
		mufasa.setLionDetails("mufasa", "king", "goldish", "paw");
		mufasa.getLionDetails();
	}
}
