package box11;

public class Pookie {
	
	public static void pyramid(int n) {
		for(int r=1 ; r<=n; r++) //outer loop
		  {
			  //spaces
			  for(int s =1; s<=(n-r); s++) {
				  System.out.print("  ");
			  }
			  
			  //stars
			  for(int k=1; k<=(2*r)-1 ; k++) {
				  System.out.print("* ");
			  } 
			  
			System.out.println();  
		  }
	}
	
	
  public static void main(String[] args) {

	 pyramid(8); 
	 pyramid(5); 
	 pyramid(18); 
	 pyramid(9); 
	 	  
}
  
}
