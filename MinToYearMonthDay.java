package com.ncu;

import java.util.Scanner;

public class MinToYearMonthDay {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter minutes: ");
		int min = input.nextInt();
		
		int totaldays = min / (60*24);
		int years = totaldays / 365;
		int remainingdaysafteryears = totaldays % 365;
		int months = remainingdaysafteryears / 30;
		int days = remainingdaysafteryears % 30;
		
		System.out.println("Years:"+years);
		System.out.println("Months:"+months);
		System.out.println("Days:"+days);
		
	}

}
