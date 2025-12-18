package box28;

interface TheNun{
	
	public static final int n =30 ;
	                    int p = 60;
	 //automatically variables are public static final
	                    
	 abstract  void kill();      
	                  void haunt();
	  //methods are automatically public and abstract                
}

class Conjuring implements TheNun{

	@Override
	public void kill() {
		System.out.println("Dara Dara ke marna");
	}

	@Override
	public void haunt() {
		System.out.println("Chup Chup ke Haunt..");
	}
	
}

public class Witcher {
  public static void main(String[] args) {
	System.out.println(TheNun.n);
	System.out.println(TheNun.p);
	
	TheNun t1 = new Conjuring();  //Upcasting
	t1.kill();
	t1.haunt();
}
}
