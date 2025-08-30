package com.codegnan.javafundamentals;
import java.util.*;

public class SI_CI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the amount you borrow or invest : ");
	    int p = sc.nextInt();
	    System.out.println("Enter the Rate of interest ");
	    int r = sc.nextInt();
	    System.out.println("Enter the Time ");
	    int t= sc.nextInt();
	    
	    double si = (p*r*t)/100;
	    
	    double total_amount = p+si;
	    System.out.println("The total amount for simple interest : " +total_amount);
	    
	    double ci = total_amount - p;
	    System.out.println("the  total amount for compound interest :" +ci);
	    sc.close();
	    
		
		
		

	}

}
