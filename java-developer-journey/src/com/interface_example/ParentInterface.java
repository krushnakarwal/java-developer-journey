package com.interface_example;

public interface ParentInterface 
{
	public void add();
	public void display();
	
	public default void defaultMethod()
	{
		int a = 100;
	}
	
	public static void staticMethod()
	{
		int b = 100;
	}
}
