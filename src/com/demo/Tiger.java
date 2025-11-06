package com.demo;

public class Tiger implements Animal{

	@Override
	public void eat() {
		System.out.println("Eats Meat");
	}

	@Override
	public void run() {
	System.out.println("Runs fast");
	}
	public static void main(String[] args) {
		Tiger t=new Tiger();
		t.eat();
		t.run();
	}
	
}
