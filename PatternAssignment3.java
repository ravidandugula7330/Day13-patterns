package com.codegnan.patternexamples;

public class PatternAssignment3 {

	public static void main(String[] args) {
		/*Question3) print below numeric Pattern
	1
	2 3
	4 5 6
	7 8 9 10
	11 12 13 14 15
	16 17 18 19 20 21 */

        int rows = 6;  
        int num = 1;
        for (int i = 1; i <= rows; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
    }

}
		
	


