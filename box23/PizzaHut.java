package box23;

class Party{    //Method Overloading (non-static method)
	
   void pizza() {  //no-parameter method
	   System.out.println("Plain Pizza..");
   }
   
   void pizza(int a) {  //1 int parameter method
	   System.out.println("Cheese Burst Pizza");
   }
   
   void pizza(double a) { //1 double para method
	   System.out.println("Margharita Pizza");
   }
   
   void pizza(int i , double j) { //2 int ,double para method
	   System.out.println("Peparoni Pizza");
   }
   
   void pizza(double x , int y) { //2 double,int para method
	   System.out.println("Farmhouse Pizza");
   }	
}

public class PizzaHut {
	
	
  public static void main(String[] args) {
	System.out.println("Pizzahut start");
	
	Party p1 = new Party(); //Object
	p1.pizza();  //Plain Pizza..
	p1.pizza(50.76); //Margharita Pizza
	p1.pizza(6.5, 80); //Farmhouse Pizza
	
	System.out.println("Pizzahut End");
}
}
