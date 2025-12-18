package box24;

class Daddy{
	int a = 100;
	void work() {
		System.out.println("Hard work..");
	}	
}

class Son extends Daddy{
	int p = 30;
	void study() {
		System.out.println("Studying..");
	}
}

public class Karanji {
  public static void main(String[] args) {
	
	  Daddy d1 = new Son(); //Upcasting
	  System.out.println(d1.a);
	  d1.work();
//	  System.out.println(d1.p);
//	  d1.study();
	  
	  System.out.println("------");
	  
	  Son s1 = (Son) d1;  //DownCasting
	  System.out.println(s1.a);
	  s1.work();
	  System.out.println(s1.a);
	  s1.study();
  }
}
