package box4;

public class Babita {
   public static void main(String[] args) {
	
	   int day = 1;     //Advance Switch
	   
	   switch(day)
	   {
	     case 1 ,500 -> System.out.println("Monday");  
	     case 2 ,'A','Z'-> System.out.println("Tuesday");     
	     case 3 -> System.out.println("Wednesday");     
	     case 4 -> System.out.println("Thursday");     
	     case 5 -> System.out.println("Friday");     
	     case 6 -> System.out.println("Saturday");     
	     case 7 -> System.out.println("Sunday");     
	     default -> System.out.println("Invaild day of Week");
	   }
}
}
