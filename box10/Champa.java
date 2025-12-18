package box10;

public class Champa {
  public static void main(String[] args) {
	
	  int rn = 7;
	  int cn = 7;
	  
	  for(int r=1; r<=rn; r++)
	  {
		  for(int c=1; c<=cn; c++) 
		  {
			  System.out.print(r+" ");
			  try {
				Thread.sleep(50);
			} catch (InterruptedException e) {
				return;			}
		  }
		  System.out.println();
	  }
}
}
