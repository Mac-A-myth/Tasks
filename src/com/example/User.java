package com.example;

import javax.swing.JOptionPane;

public class User {
	public static void main(String[] args) {
	int s1=Integer.parseInt(JOptionPane.showInputDialog("Enter a number"));
	int s2=Integer.parseInt(JOptionPane.showInputDialog("Enter another number"));
	JOptionPane.showMessageDialog(null, "The Addition is "+ (s1+s2));
	}
}
