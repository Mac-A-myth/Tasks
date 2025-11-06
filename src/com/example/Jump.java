package com.example;

public class Jump {
	public static void main(String[] args) {
		  FIRST: 
				    for(int i=0;i<5;i++)
				    SECOND:
				    for(int j=0;j<5;j++) {
				    	if(j==2) {
				    		break FIRST;
				    	}
				    	System.out.println("i: "+i+",j: "+j);
				    }
	}
}