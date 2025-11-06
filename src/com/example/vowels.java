package com.example;

import java.util.Scanner;

public class vowels {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter a String");
		String str= sc.nextLine();
		String vowel="aeiou";
		String str2="";
		int count=0;
		String low=str.toLowerCase();
		for(int i=0;i<5;i++)
		{
			for(int j=0;j<low.length();j++)
			{
				if(low.charAt(j)==vowel.charAt(i))
				{
					count++;
					str2=str2+low.charAt(i);
				}
			}
		}
		System.out.println("Total no. of vowels: "+count);
		System.out.println("Vowels present: "+str2);
		sc.close();
	}

}
