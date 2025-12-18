package box12;

import java.util.Scanner;

public class DDLJ {
	
	public static int linearSearch(int[] arr, int key) {
		
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]==key) {
				return i;
			}
		}
		return -1;
	}
		
   public static void main(String[] args) {	
	   int[] arr = {45,20,15,70,60,30,90,75,61,9};
	
	   Scanner sc = new Scanner(System.in);
	   System.out.println("Enter a key Element to find Index");
	   int key = sc.nextInt();	
	   
	   int res = linearSearch(arr, key);
	   
	   if(res != -1) {
		 System.out.println(key+" is Present in Index "+res);  
	   }else {
		   System.out.println(key+" Doesn't Exist");
	   }
   }
}
