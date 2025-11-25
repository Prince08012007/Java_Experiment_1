package com.ncu;

public class MinutesToYears {

	public static void main(String[] args) {
		 int minutes = 5612345; 

	        int minutesInYear = 60 * 24 * 365; // 1 year = 525600 minutes
	        int years = minutes / minutesInYear;
	        int remainingMinutes = minutes % minutesInYear;
	         

	        System.out.println(minutes + " minutes is approximately " + years + " years " + remainingMinutes + " remainingMinutes. ");
	    }
	}
