package Collbox31;

public class Account {
  public static void main(String[] args) {
	
	  int[] arr = {34,56,78,89,90,23,56,67,89};
	 
	  //normal for Loop
	  for(int i=0; i<arr.length; i++) {
		  System.out.println(arr[i]);
	  }  
	  System.out.println("-------------");
	  
	  for(int n : arr) {
		 System.out.println(n); 
	  }
}
}
