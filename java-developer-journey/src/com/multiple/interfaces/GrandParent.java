package com.multiple.interfaces;

public interface GrandParent 
{
	default void show()
	{
		System.out.println("Grand Parent Method");
	}

}
