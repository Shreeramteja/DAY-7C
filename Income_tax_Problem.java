package com.codegnan.javafundamentals;
import java.util.Scanner;

public class Income_tax_Problem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your salary :");
		int s = sc.nextInt();
		double salary =(s<300000)?s*0.05:(s>=300000&&s<=1000000)?s*0.10:(s>1000000)?s*0.15:0;
		System.out.println(salary);
		sc.close();
		

	}

}
