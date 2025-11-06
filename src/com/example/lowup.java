package com.example;

public class lowup {
	public static void main(String[] args) {
		String str= "WeLcOmE";
		String str2="";
		for(int i=0;i<str.length();i++)
		{
			if(Character.isUpperCase(str.charAt(i)))
			{
				str2+=Character.toLowerCase(str.charAt(i));
			}
			if(Character.isLowerCase(str.charAt(i)))
			{
				str2+=Character.toUpperCase(str.charAt(i));
			}
		}
		System.out.println(str2);
	}
}