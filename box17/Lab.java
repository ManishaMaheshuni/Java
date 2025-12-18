package box17;

class Robot{
	
	String name;  //non-static global variables
	double mem;
	double bCap;
	
	//Constructor
	public Robot(String name, double mem, double bCap) {
		this.name = name;
		this.mem = mem;
		this.bCap = bCap;
	}
	
	void info() {
		System.out.println("Robo Name is "+name
				+" Memory is "+mem+"Tera Bite,  Battery Cap is "+bCap);
	}	
}

public class Lab {
  public static void main(String[] args) {
	System.out.println("Lab start");
	
	Robot r1 = new Robot("Chitti", 1, 20000); //Object
	r1.info();
	
	System.out.println("-------");
	
	Robot r2 = new Robot("GOne",1.5, 10000);
	r2.info();
	
	System.out.println("Lab End");
}
}
