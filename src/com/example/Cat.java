package com.example;

public class Cat {
	
	public static void main(String[] args) {
		Cat c = new Cat(); 
		System.out.println(c);//Indirectly access toString() method of Object class
	}
	@Override
	public String toString() {
		return "Cat []";
	}
}
