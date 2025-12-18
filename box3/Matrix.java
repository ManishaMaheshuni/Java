package box3;

public class Matrix {
   public static void main(String[] args) {
	
	   char gen = 'M';
	   
	   if(gen =='M' || gen=='m' || gen==65) 
	   {
		   System.out.println("Mard..");
	   }
	   else if(gen=='F' || gen=='f' || gen==90)
	   {
		   System.out.println("Stree...");
	   }
	   else if(gen=='O' || gen=='o')
	   {
		   System.out.println("Orry Wale log...");
	   }
	   else
	   {
		System.out.println("Invalid Gender..");   
	   }
}
}
