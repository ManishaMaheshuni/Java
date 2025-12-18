package box30;

class Asia{
	
	String s ="Bharat";
	
	void cricket() {
		System.out.println("Asia Cup");
	}
}

class Earth {
	Asia a1 = new Asia();
	
	int e = 3000;
	void gravity() {
		System.out.println("9.8m/s..");
	}
}

class SolarSystem {
	Earth e1 = new Earth();
	
	double d = 8.5;
	
	void rotation() {
		System.out.println("rotating in orbit");
	}	
}

class Milkyway{
	SolarSystem s1 = new SolarSystem();
	
	int m = 2;
	void fusion() {
		System.out.println("Big bang ..");
	}
}

public class Space {
  public static void main(String[] args) {
	
	  Milkyway m1 = new Milkyway();
	  System.out.println(m1.s1.e1.a1.s);
	  m1.s1.e1.a1.cricket();
	  
	  m1.s1.e1.gravity();
	  m1.s1.rotation();
}
}
