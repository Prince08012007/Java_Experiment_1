package com.ncu;

import java.util.Scanner;

public class DaysToYears {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int days;
		days=input.nextInt();
		System.out.println("Days:"+days);
		System.out.println("Weeks:"+days/7);
		System.out.println("Years:"+days/365);

	}

}
