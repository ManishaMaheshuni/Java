package box4;

public class JalPari {
   public static void main(String[] args) {
	
	   String food = "Paneer";
	   
	   switch(food)
	   {
	   case "Paneer","Noodles" -> System.out.println(food+" price is 250rs");
	   case "VadaPav","Samosa" -> System.out.println(food+" price is 10rs");
	   case "MisalPav","Lassi","Dosa" -> System.out.println(food+" price is 50rs");
	   case "Tea" -> System.out.println(food+" price is 10rs");
	   default -> System.out.println("Item Katham Kal Ana");
	   }
}
}
