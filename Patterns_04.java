package com.codegnan.patternexamples;

public class Patterns_04 {

	public static void main(String[] args) {
		 int rows = 5; // number of rows

	        for (int i = rows; i >= 1; i--) { // loop for rows
	            for (int j = 1; j <= rows - i; j++) { // print spaces
	                System.out.print("  ");
	            }
	            for (int k = 1; k <= i; k++) { // print stars
	                System.out.print("* ");
	            }
	            System.out.println(); // move to next line
	        }
	    }
	}