package com.abstraction;

public abstract class AbstractClass 
{
	public AbstractClass()
	{
		System.out.println("Parent Constructor ");
	}
	abstract void start();
	
	public void show()
	{
		this.name();
		System.out.println("Show your laptop screen");
	}
	
	static void display()
	{
		System.out.println("This is my  laptop");
	}
	
	private void name()
	{
		System.out.println("Paremt Private method ");
	}
	
}
