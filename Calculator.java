package com.ncu;

import java.util.Scanner;

public class Calculator {
   public static void main(String[] args) {
	   Scanner input = new Scanner(System.in);
	   double a,b;
	   a= input.nextDouble();
	   b= input.nextDouble();
	   System.out.println("add:"+ (a+b));
	   System.out.println("subtract:"+ (a-b));
	   System.out.println("multiply:"+ (a*b));
	   System.out.println("divide:"+ (a/b));
   }
}
