package com.hierachical_inheritance;

public class MainClass 
{
	public static void main(String [] args)
	{
		Dog d = new Dog();
		d.eat();
		d.bark();
		
		Cat c = new Cat();
		c.eat();
		c.meow();
		
		Lion l = new Lion();
		l.eat();
		l.roar();
	}

}
