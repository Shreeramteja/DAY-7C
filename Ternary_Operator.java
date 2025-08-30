package com.codegnan.javafundamentals;
import java.util.*;

public class Ternary_Operator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age");
		int age = sc.nextInt();
		String result = age>=18?"major":"Minor";
		System.out.println(result);
		System.out.println("enter a number");
		int num = sc.nextInt();
		String res = num>0?"positive":"negative";
		System.out.println(res);
		System.out.println("Enter a year");
		int year = sc.nextInt();
		String a = year%4==0?"leap year":"Not a leap year";
		System.out.println(a);
		System.out.println("enter a number");
		int n = sc.nextInt();
		System.out.println("enter a number");
		int m = sc.nextInt();
		int number = n>m?n:m;
		System.out.println(number);
		System.out.println("Enter the marks of student");
		int mar = sc.nextInt();
		String marks = mar>=33?"Pass":"Fail";
		System.out.println(marks);
		
		System.out.println("Enter a number");
		int s = sc.nextInt();
		String g = s%5==0&&s%3==0?"Divisible by 3 and 5":"not divisible by 3 and 5";
		System.out.println(g);
		System.out.println("Enter your shopping bill");
		int sh = sc.nextInt();
		String shopping = sh>1000?"10% sicount":"Not applicable for 10% discount";
		System.out.println(shopping);
		sc.close();

	}

}
// eligible or not
// positive or negative
//leap year or not
//greater of two number
//student pass or fail
//number divisible by both 3 and 5
//your shopping bill is more than 1000 apply 10% discount