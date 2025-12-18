package box15;

public class Defender {
   
	String colour;
	int speed;
	double mil;   //non-static global var
	
	void info() {  //non-static mthod
	  System.out.println("Defender Colour is "
	     +colour+" Speed is "+speed+" Milage is "+mil);	
	}
}
