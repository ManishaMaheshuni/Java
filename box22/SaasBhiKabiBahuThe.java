package box22;

class Granny extends Object{  //MultiLevel Inheritance
	
	void love() {
		System.out.println("Dadi ka Pyaar..");
	}
}

class Mom extends Granny{
	
	void care() {
		System.out.println("Caring..");
	}
}

class Beti extends Mom{
	
	void kalesh() {
		System.out.println("Kam chor beti..");
	}
}

public class SaasBhiKabiBahuThe extends Object {
  public static void main(String[] args) {
	System.out.println("Main start");
	
	Mom m1 = new Mom();
	m1.love();
	m1.care();
	  //m1.kalesh();  //CTE
	System.out.println("----------");
	
	Beti b1 = new Beti();
	b1.love();
	b1.care();
	b1.kalesh();
	
	System.out.println("Main End");
}
}
