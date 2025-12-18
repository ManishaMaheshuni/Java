package box11;

public class Egypt {
  public static void main(String[] args) {
	
	  int n =10;
	  
	  for(int r=1; r<=n; r++) //outer loop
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
}
