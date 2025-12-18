package box12;

public class PavBhaji {
  public static void main(String[] args) {
	
	  int[] arr = {45,50,60,80,11,15,17};
	  int sum= 0;
	  
	  for(int i=0; i<arr.length; i++)
	  {
		  if(i%2 ==0) {
			  sum= sum+arr[i];
		  }
	  }
	  
	  System.out.println("Sum of Even Elements "+sum);
}
}
