package com.ncu;

import java.util.Scanner;

public class SwapTwoNums {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int a,b,c;
		a=input.nextInt();
		b=input.nextInt();
		c=b;
		b=a;
		a=c;
		System.out.println("numbers after swapping:"+a+" "+b);
	}

}
