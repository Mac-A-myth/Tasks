package com.demo;

public class Peacock implements Animal,Bird 
{

	@Override
	public void eat() 
	{
		System.out.println("Eats Insects");
	}

	@Override
	public void fly() 
	{
		System.out.println("Flies fast");
	}

	@Override
	public void run() {
	  System.out.println("Runs slowly");
	}
	public static void main(String[] args) {
		Peacock b=new Peacock();
		b.eat();
		b.run();
		b.fly();
	}
}
