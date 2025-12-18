package box27;

abstract class Raaz {
	String s;
	int num;
		
	public Raaz(String s, int num) {
		this.s = s;
		this.num = num;
	}
	//we can write constructor in Abstract class
	
	 abstract void kill();
}

class Bhediya extends Raaz{

	int b ;
	
	public Bhediya(String s, int num, int b) {
		super(s, num);   //constructor chaining
		this.b = b;
	}

	@Override
	void kill() {
		System.out.println("Nakhoon se Marna....");
	}
}


public class HayGarmi {
   public static void main(String[] args) {
	System.out.println("HayGarmi start");
	
	Raaz b1 = new Bhediya("Yadav",786, 50); //Upcasting
	b1.kill();
	
	/*can abstract class have constructors? 
------->yes      but it has to be invoked by the subclass-constructor  
either implicitly or explicitly using super(); */
	
	System.out.println("HayGarmi End");
}
}
