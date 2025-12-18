package box11;

public class HeraThakur {
	
	public static void diamond(int n) {
		//first half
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
		  
		  //second half
		  for(int r=n-1; r>=1; r--) //outer loop
		  {
			  //spaces
			  for(int s =1; s<=(n-r); s++) {
				  System.out.print("  ");
			  }
			  
			  //stars
			  for(int k=1; k<=(2*r)-1 ; k++) {
				  System.out.print("O ");
			  }
			  
			System.out.println();  
		  }
	}
	
   public static void main(String[] args) {
	  System.out.println("Thakur  start");
	  
	  diamond(7);
	  
	  diamond(12);
	  
	  System.out.println("Thakur  End");
   }
}
