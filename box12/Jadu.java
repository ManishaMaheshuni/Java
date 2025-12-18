package box12;

public class Jadu {
  public static void main(String[] args) {
	
	  int[] arr = {20,25,15,35,72,60,85,25,12,50};
	  int max = arr[0];
	  
	  for(int i=0; i<arr.length; i++)
	  {
		  if(arr[i]> max) 
		  {
			  max = arr[i];
		  }
	  }
	  
	  System.out.println("Max Element is "+max);
	  
	  
	  
//	  System.out.println("Total Length :"+arr.length); //10
//	  System.out.println("Start Index "+arr[0]); //20
//	  System.out.println("End Index "+arr[9]); //50
}
}
