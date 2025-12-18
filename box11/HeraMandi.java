package box11;

public class HeraMandi {
	
	public static void diamond(int n) {
		//first half
		  for(int r=5; r<=n; r++) //outer loop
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
		  
		//Second half
		  for(int r=n-1; r>=1; r--) //outer loop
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
		System.out.println("Main start");
		System.out.println();
		System.out.println();
		diamond(8);
		
		System.out.println("Main End");
	}
}
