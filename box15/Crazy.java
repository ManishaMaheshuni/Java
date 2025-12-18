package box15;

import java.util.Scanner;

public class Crazy {
   public static void main(String[] args) {
	
	  Scanner sc = new Scanner(System.in);
	  System.out.println("Enter the Size of Array you Like to Create");
	  int size= sc.nextInt();
	  
	   int[] arr = new int[size];
	   
	   System.out.println("------------");
	  
	   //for loop used to store elements in array
	   for(int i=0; i<arr.length; i++) {
		  System.out.println("Enter "+i+" element");
		  arr[i]= sc.nextInt(); 
	   }
	   
	  System.out.println("-----------");
	  int max = arr[0];
	//for loop used to PRINT elements in array
	   for(int i=0; i<arr.length; i++) {
		  if(arr[i]>max) {
			  max=arr[i];
		  }
	   }
	   System.out.println("Maximum num is "+max);
}
}
