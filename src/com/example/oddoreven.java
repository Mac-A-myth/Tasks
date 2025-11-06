package com.example;

import java.util.Scanner;

public class oddoreven {
public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	System.out.println("Enter a number");
	int a=sc.nextInt();
	if(a%2==0)
	{
		System.out.println(a +" Is Even");
	}
	else
	{
		System.out.println(a +" Is odd");
	}
	sc.close();
}
}
