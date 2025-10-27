package com.codegnan.patternexamples;

public class PatternAssignment1 {

	public static void main(String[] args) {
		/*Question1) Print the below pattern
	 * * * *
	   * * *
	     * *
	       * */
   int n=4;
   for(int i=0; i<=n; i++) {
	   for(int j=0; j<i; j++) {
		   System.out.print(" ");
	   }
	   for(int k=i; k<n; k++) {
	   System.out.print("*");
	
	}
	System.out.println();

	}
	}

}

