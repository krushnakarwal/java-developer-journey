package com.this_and_super_keywords;

public class ParentClass 
{
    String name;
    long  mobNO;
	String work = "Mason";

	
	public ParentClass()
	{
		System.out.println("Deafault Constructor from Parent Class");
	}
	
	public ParentClass(String name,long mobNo)
	{
		this();
		this.name = name;
		this.mobNO = mobNo;
		System.out.println("Parametrized Constructor From Parent Class");
	}
	public void parentMethod()
	{
		System.out.println("Parent Name = "+ name);
		System.out.println("Parent Mobile NO = "+ mobNO);
		System.out.println();
	}


}
