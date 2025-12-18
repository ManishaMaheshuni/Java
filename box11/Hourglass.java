package box11;

public class Hourglass {
  
	public static void hollowPyramid(int n) {
		//first half
		  for(int r=n; r>1; r--) //outer loop
		  {
			  //spaces
			  for(int s =1; s<=(n-r); s++) {
				  System.out.print("  ");
			  }
			  
			  //stars
			  for(int k=1; k<=(2*r)-1 ; k++) {
				
				  if(k==1 || k==(2*r)-1 ||r==n) {
					  System.out.print("O ");
				  }
				  else if( r==n
						  ||r==(n-6)
						  ||r==(n-5)
						  ||r==n-4
						  ||r==n-3
			              ||r==n-2) {
					  System.out.print("* ");
				  }else {
					  System.out.print("  ");
				  }
			  }
			  
			System.out.println();  
		  }
		
		
		//Second  half
		  for(int r=1; r<=n; r++) //outer loop
		  {
			  //spaces
			  for(int s =1; s<=(n-r); s++) {
				  System.out.print("  ");
			  }
			  
			  //stars
			  for(int k=1; k<=(2*r)-1 ; k++) {
				  
				  if(k==1 || k==(2*r)-1 ||r==n) {
					  System.out.print("O ");
				  }
				  else  if(k==1 || k==(2*r)-1 || r==n 
						  ||r==(n-1)
						  ||r==(n-2)
						  || k==r) {
					  System.out.print("* ");
				  }else {
					  System.out.print("  ");
				  }
			  }
			  
			System.out.println();  
		  }
	}
	
	
	
	
	
	public static void main(String[] args) {
		hollowPyramid(8);
	}
}
