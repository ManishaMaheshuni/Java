package box11;

public class LalBaugChaRaja {
	
	public static void revPyramid(int n) {
		  for(int r=n; r>=1; r--) //outer loop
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
	  revPyramid(7);
	  revPyramid(12);
    }
}
