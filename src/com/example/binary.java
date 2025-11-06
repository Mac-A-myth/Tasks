package com.example;

import java.util.Scanner;

public class binary {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter a  number:");
		int num=sc.nextInt();
		String BIN="";
		int r;
		
		while(num>0)
		{  
			
			r=num%2;
			BIN=BIN+Integer.toString(r);
			num=num/2;
		}
		StringBuilder  s = new StringBuilder(BIN);
		s.reverse();
		System.out.println(s.toString());
		
	}

}