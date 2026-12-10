package com.interface_example;

public interface ChildClass extends ParentInterface
{

	@Override
	public void add();

	@Override
	public default void display() {
		System.out.println("Addition of two numbers : ");
		
	}
	

}
