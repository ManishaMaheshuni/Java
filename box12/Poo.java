package box12;

public class Poo {
  public static void main(String[] args) {
	
	  int[] arr = {2,3,4,1,2,3,2,2,3,3,1,1,1,2,3,2};
	  int key = 2; //2 inch pipe client needs
	  int count =0;
	  
	  for(int i=0; i<arr.length;i++) {
		  if(arr[i]==key) {
			  count++ ;
		  }
	  }
	  System.out.println(key+" inch Pipe Occured "+count+" times");
}
}
