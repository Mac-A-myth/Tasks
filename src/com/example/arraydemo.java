package com.example;

//import java.util.Scanner;

public class arraydemo {
	public static void main(String[] args) {
//		int marks[]= new int[5];
//		int count=0;
//    	Scanner S=new Scanner(System.in);
//		for(int i=0;i<marks.length;i++)
//		{
//			System.out.println("Enter a mark");
//			marks[i]=S.nextInt();
//			if(marks[i]<40)
//			{
//				count++;
//			}
//			
//		}
//		System.out.println("No. of Subjects failed :"+count);
		
//		int arr[][]	= new int[2][3];
//		for(int i=0;i<2;i++)
//		{
//			for(int j=0;j<3;j++)
//			{
//				System.out.println("Enter a Number");
//				arr[i][j]=S.nextInt();
//			}
//		}
//		
//		for(int i=0;i<2;i++)
//		{
//			for(int j=0;j<3;j++)
//			{
//				System.out.print(arr[i][j]+"\t");
//			}
//			System.out.println();
//		
    for(int i=1;i<=5;i++)
    {
    	for(int j=i;j>=i	;j--)
    		System.out.print("* ");
    	System.out.println();
    }
	}		
}
