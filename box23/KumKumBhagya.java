package box23;

class Father{
	
	 void house() {
		System.out.println("2 Floor Building");
	}
}

class Kunal extends Father{
	
	@Override
	 void house() {
		System.out.println("4 Floor Building ,roof top garden");
	}
}

public class KumKumBhagya {
  public static void main(String[] args) {
	System.out.println("Main start");
	
	Kunal k1 = new Kunal();
	k1.house(); //4 Floor Building ,roof top garden
	//
	
	System.out.println("Main End");
}
}
