package box10;

public class Modak {
  public static void main(String[] args) {
	
     //your name
	  int rn = 13;
	  int cn = 13;
	  
	 for(int r=1; r<=rn; r++)
	 {
		 for(int c=1; c<=cn; c++) 
		 {
			 if(r+c==rn+1 || c==cn || r==rn) {
				System.out.print("* "); 
			 }else {
				 System.out.print("  ");
			 }
		 }
		 System.out.println();
	 }
}
}
