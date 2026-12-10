package com.method_overriding;

public class CardPayment extends Payment
{
	public void pay(double amount) 
	{
        System.out.println("Paid ₹" + amount + " via Debit/Credit Card");
	}
	
	public static void main(String [] args)
	{
		Payment p1 = new Payment();
		Payment p2 = new CardPayment();
		Payment p3 = new UPIPayment();
		
		p1.pay(100);
		p2.pay(200);
		p3.pay(400);
		
		
	}
}
