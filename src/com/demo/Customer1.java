package com.demo;

import java.util.Scanner;

public class Customer1 extends ICICIBank {
 public static void main(String[] args) {
	Customer1 C =new Customer1();
	Scanner s =new Scanner(System.in);
	System.out.println("Enter amount:");
	int amount=s.nextInt();
	C.interestRate(amount);
	s.close();
}
}
