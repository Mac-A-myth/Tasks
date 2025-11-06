package com.example;


public class Bank {

	public int amount=2000;
	public int interest=1000;


public static void main(String[] args) 
{
	Bank b1=new Bank();
	Calc.add(b1.amount, b1.interest);

	Bank b2=new Bank();
	b2.amount=10000;
	b2.interest=2000;
	Calc.add(b2.amount, b2.interest);
	}
}
