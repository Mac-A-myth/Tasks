package com.demo;

import java.util.Scanner;

public class Customer2 extends SBIBank {
 public static void main(String[] args) {
	Customer2 C =new Customer2();
	Scanner s =new Scanner(System.in);
	System.out.println("Enter amount:");
	int amount=s.nextInt();
	C.interestRate(amount);
	s.close();
}
}
