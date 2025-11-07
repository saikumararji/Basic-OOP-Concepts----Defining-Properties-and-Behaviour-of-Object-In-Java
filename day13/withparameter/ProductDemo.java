package com.day13.withparameter;



//Blc
class Product 
{
	int productId;
	String productName;
	Double productPrice;

	public void setProductData(int id, String name, double price) 
	{
		productId = id;
		productName = name;
		productPrice = price;
	}

	public void getProductInfo() 
	{
		System.out.println("Product Id is : " + productId);
		System.out.println("product name is : " + productName);
		System.out.println("product Price is : " + productPrice);
	}
	
}

// ELC
public class ProductDemo
{
	public static void main(String[] args)
	{
		Product gold = new Product();
		
		gold.setProductData(69, "tomato", 65000);
		gold.getProductInfo();

	}
}
