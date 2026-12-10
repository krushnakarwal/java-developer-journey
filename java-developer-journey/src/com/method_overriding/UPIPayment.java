package com.method_overriding;

public class UPIPayment extends Payment
{
	public void pay(double amount)
	{
		System.out.println("Paid ₹" + amount + " via UPI (Instant transfer)");
	}

}
