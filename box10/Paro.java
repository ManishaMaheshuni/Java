package box10;

public class Paro {
  public static void main(String[] args) {
	
	  int rn = 5;
	  int cn = 5;
	  
	  for(int r=1; r<=rn; r++)
	  {
		  for(int c=1; c<=cn; c++) 
		  {
			 if((r+c)%2 == 0) {
				 System.out.print("😎 ");
			 }else {
				 System.out.print("O ");
			 }
		  }
		  System.out.println();
	  }
}
}
