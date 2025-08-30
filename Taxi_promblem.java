package com.codegnan.javafundamentals;
import java.util.Scanner;

public class Taxi_promblem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many kilometers you travelled :");
		double k = sc.nextInt();
		double d =(k<=2)?50:(k<=8)?50:(k<=10)?50+((k-2)*15):50+(8*15)+(k-10)*10;
		d = (k>20)?d*0.95:d;
		System.out.println(d);
		

	}

}
