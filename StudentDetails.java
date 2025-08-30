package com.codegnan.javafundamentals;

import java.util.Scanner;

public class StudentDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter students name :");
		String sname = sc.next();
		System.out.println("Enter students roll_no :");
		int roll_no = sc.nextInt();
		System.out.println("Enter students age :");
		int age = sc.nextInt();
		System.out.println("Enter students Grade :");
		char grade = sc.next().charAt(0);
		
		System.out.println("Name :" + sname);
		System.out.println("roll_no :" +roll_no);
		System.out.println("age :" +age);
		System.out.println("Grade :" +grade);
		sc.close();
		

	}

}
