package pack;

import java.util.Scanner;

public class sumofnumbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num= sc.nextInt();
		for(int i=2;i<=Math.sqrt(num);i++)
		{
			if(num%i==0)
			{		 System.out.println("Not Prime");
			    return;
			}
			 
		}
			System.out.println("Prime");
			sc.close();
	}

}
