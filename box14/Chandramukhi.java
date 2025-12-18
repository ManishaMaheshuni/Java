package box14;

class Rakhi{
	
	 String r = "Zinda Lash";  //non-static global var
	
	void kalesh() { //non-static method
		System.out.println("kalesh method");
	}
}

public class Chandramukhi {
	
	 int a = 44; //non-static global var
	
	 void hawan() { //non-static method
		System.out.println("hawan karenge hawan karenge");
	}
	
   public static void main(String[] args) {
	System.out.println("C start");
	
	System.out.println(new Chandramukhi().a);
	new Chandramukhi().hawan();
	
	System.out.println("-------");
	
	System.out.println(new Rakhi().r);
	new Rakhi().kalesh();
	
	System.out.println("------");
	
	System.out.println(new Basanti().d);  //54.54
	new Basanti().nachana();
	
	System.out.println("C End");
}
}
