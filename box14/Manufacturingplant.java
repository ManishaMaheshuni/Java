package box14;

class Tesla{
	int price=78;
	String color;  ///non-static global var
	
	void race() {
		System.out.println("Racing..");
	}
}

public class Manufacturingplant {
   public static void main(String[] args) {
	System.out.println("Main start");
	
	Tesla t1 = new Tesla();
	System.out.println(t1);
	
	System.out.println("------");
	
	Tesla t2 = new Tesla();
	System.out.println(t2);
	
	System.out.println("Main End");
}
}
