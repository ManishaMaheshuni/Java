package box4;

public class Popatlal {
	public static void main(String[] args) {
	
	  char gen = 'f';
	  
	  switch(gen)
	  {
	     case 'M','m',65,90 -> System.out.println("Mard..");
	     case 'F','f'-> System.out.println("Stree.."); 
	     case 'O','o'-> System.out.println("Orry Wale log..");    
	     default -> System.out.println("Invaild gender");
	  }
}
}
