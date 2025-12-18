package box14;

class Ferrari{
	
	String colour ="Red";
	int speed = 220;
	int hp = 1500;       //non-static global variables
	
	void info() {
		System.out.println("Car colour :"+colour
				+"  Speed :"+speed+" HoursePower is"+hp);
	}
}

public class FerrariWorld {
  public static void main(String[] args) {
    System.out.println("FW start");
    
    Ferrari f1 = new Ferrari(); //object 1
    Ferrari f2 = new Ferrari(); //object 2
    Ferrari f3 = new Ferrari(); //object 3
    
    f1.colour="Pink";
    f2.speed=250;
    f3.hp=2000;
    

    new Ferrari().info();
    f2.info();
    f3.info();
    
    System.out.println("FW End");
}
}
