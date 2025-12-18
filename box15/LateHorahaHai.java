package box15;

import java.util.Scanner;

public class LateHorahaHai {
  public static void main(String[] args) {
	System.out.println("Main start");
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter total Rows");
	int rn = sc.nextInt();
	System.out.println("Enter total Columns");
	int cn = sc.nextInt();
	
	int[][] arr2d = new int[rn][cn];
	System.out.println("---------------");
	
	//used to store elements in 2D array
	for(int r=0; r<rn; r++) {
		for(int c=0; c<cn; c++) {
			System.out.println("Enter ("+r+","+c+") Element");
			arr2d[r][c]= sc.nextInt();
		}
		System.out.println();
	}
	 
	System.out.println("-----------");
	

	//used to PRINT elements of 2D array
	for(int r=0; r<rn; r++) {
		for(int c=0; c<cn; c++) {
			System.out.print(arr2d[r][c]+" ");
		}
		System.out.println();
	}
	
	System.out.println("Main End");
}
}
