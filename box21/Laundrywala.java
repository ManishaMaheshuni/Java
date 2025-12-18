package box21;

class Papa {
	
	void work() {
		System.out.println("Hard working");
	}
	
	void love() {
		System.out.println("pyaar..");
	}
}

class Devendra extends Papa{
	
	void masti() {
		System.out.println("Ganja Fukna...");
	}
}

public class Laundrywala {
  public static void main(String[] args) {
	System.out.println("Main start");
	
	Papa p1 = new Papa();
	p1.work();
	p1.love();
	  //p1.masti(); //CTE
	System.out.println("-------");
	
	Devendra d1 = new Devendra();
	d1.love();
	d1.work();
	d1.masti();
	
	System.out.println("Main End");
}
}
