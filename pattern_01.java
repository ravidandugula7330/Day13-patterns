package com.codegnan.patternexamples;

public class pattern_01 {

	public static void main(String[] args) {
	int rows =5,columns=5;
	//outer for loop for rows.
	/*for(int i = 1;i <=rows; i++) {
	//inner for loop for columns.
		for (int j=1; j<=i; j++) {
			//System.out.print("*");//print the columns for*.
		//System.out.print((6-i) +" ");
		//System.out.print(j +"");
		//System.out.print((6-j +""));
		//System.out.print((char) (96+i)+" ");
		//System.out.print((char) (96+j) + " ");
		}
	System.out.println();//move to the next row
	}*/
	for (int i=0; i<=rows; i++) {
	for (int j=0; j<=rows-i; j++){
	
	//System.out.print((5-i) +" ");
		//System.out.print((5-j) +" ");
	//System.out.print(j +" ");
		System.out.print((char) (96+i)+" ");
		//System.out.print((char) (96+j) + " ");
	}
	System.out.println();
   
	}
  }
}
