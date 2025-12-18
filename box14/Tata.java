package box14;

class Nano{
	
	String colour ="blue";
	int speed=100;
	
	void details() {
		System.out.println("Car Colour is "+colour+" Speed is "+speed);
	}
}


public class Tata {
	
   public static void main(String[] args) {
	System.out.println("Main start");
	
	Nano n1 = new Nano();  //Object 1
	Nano n2 = new Nano();  //Object 2
	Nano n3 = new Nano();  //Object 3
	
	System.out.println(n1); //box14.Nano@6f539caf
	System.out.println(n2); //box14.Nano@79fc0f2f
	System.out.println(n3); //box14.Nano@50040f0c
	
	n1.colour="Red";
	 n2.speed= 125;
	
	System.out.println(n1.colour); //blue //Red
	System.out.println(n1.speed); //100
	 
	System.out.println("----------");
	
	System.out.println(n2.colour); //blue
	System.out.println(n2.speed); //100 //125
	
	System.out.println("----");
	System.out.println(n3.colour); //Blue
	System.out.println(n3.speed); //100
	
	System.out.println("Main End");
  }
}
