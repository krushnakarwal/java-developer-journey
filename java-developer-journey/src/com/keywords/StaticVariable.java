package com.keywords;

public class StaticVariable 
{
	int normalVariable;
	static int staticVariable;
	
	public void display() 
	{
	    for(int i = 0;i < 4;i++)
	    {
	    	normalVariable++;
			staticVariable++;
			
		 System.out.println("Normal Variable = "+ normalVariable+"    "+"StaticVariable = "+ staticVariable);
	     }
	}
	
	public static void main(String [] args)
	{
		StaticVariable obj1 = new StaticVariable();
		StaticVariable obj2 = new StaticVariable();
		obj1.display();
		obj2.display();
	}
 
}
