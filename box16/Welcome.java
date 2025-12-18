package box16;

public class Welcome {

	String colour; // non-static global variable
	int speed; // non-static global variable

	{ // non-static block 1
		System.out.println("Inside non-static block 1");
		colour = "Red";
		speed = 360;
	}
	
	Welcome(){   //Constructor
		System.out.println("Inside Welcome Constructor");
		colour = "Grey";
		speed = 125;
	}

	public static void main(String[] args) {
		System.out.println("Main start");
       
		Welcome w1 = new Welcome(); //Object 1
		System.out.println(w1.colour);
		System.out.println(w1.speed);
		System.out.println("-------------");
		
		Welcome w2 = new Welcome(); //Object 2
		
		System.out.println("Main End");
	}

	{ // non-static block 2
		System.out.println("Inside non-static block 2");
		colour = "Black";
		speed = 250;
	}
}
