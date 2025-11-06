package com.demo;

public class ICICIBank  implements Loan{

	@Override
	public void interestRate(int amount) {
		if(amount<1000)
		{
			System.out.println("Interest rate : 1%");
		}
		if(amount>1000&&amount<5000)
		{
			System.out.println("Interest rate : 5%");
		}
		if(amount>5000)
		{
			System.out.println("Interest rate 10%");
		}
	}
}
