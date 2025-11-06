package com.example;

public class Strcomp {
	public static void main(String[] args) {
		String str1=new String("Welcome to JAVA Programming");
		String rev="";
		for(int i=str1.length()-1;i>=0;i--)
		{
			rev+=str1.charAt(i);
		}
		System.out.println(rev);
		System.out.println(str1.replace('e','x'));
		System.out.println(str1.repeat(3));
		String arr[]=str1.split(" ");
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
}
}
