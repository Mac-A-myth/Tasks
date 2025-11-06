package com.demo;

public class SBIBank implements Loan{

		@Override
		public void interestRate(int amount) {
			if(amount<1000)
			{
				System.out.println("Interest rate : 2%");
			}
			if(amount>1000&&amount<5000)
			{
				System.out.println("Interest rate : 3%");
			}
			if(amount>5000&&amount<10000)
			{
				System.out.println("Interest rate : 8%");
			}
			if(amount>10000)
			{
				System.out.println("Interest rate :10%");
			}
		}
	}

