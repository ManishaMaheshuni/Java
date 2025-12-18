package box25;

class Pitaji{

}

class Hrushikesh extends Pitaji{
	
}

class Namrata extends Pitaji{
	
}

public class BhaiDooj {
  public static void main(String[] args) {
	System.out.println("Main start");
	
	Pitaji p1 = new Hrushikesh(); //Upcasting
	
	Namrata n1 = (Namrata)p1; //downcasting
	                //ClassCastException

	System.out.println("Main End");
}
}
