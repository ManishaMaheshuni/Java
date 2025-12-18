package box10;

public class Suhani {
  public static void main(String[] args) {
	
	  int rn = 13;
	  int cn = 13;
	  
	 for(int r=1; r<=rn; r++)
	 {
		 for(int c=1; c<=cn; c++) 
		 {
			 if(r==1 || r==rn || c==1 || c==cn
					 ||r==c
					 || r+c==(rn+1)) {
				System.out.print("  "); 
			 }else {
				 System.out.print("* ");
			 }
		 }
		 System.out.println();
	 }
}
}
