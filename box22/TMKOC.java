package box22;
     //Explicit Constructor call
class ChampakChacha extends Object{
	
	ChampakChacha(int i , int j){  //no-parameter method
		System.out.println(i+" "+j+" --Inside ChampakChacha Constructor..");
	}
}

class Jhetalal extends ChampakChacha{
	
	Jhetalal(String s){
		super(45, 75);
		System.out.println(s+"  Jhetalal  Const..");
	}
}

class Tappu extends  Jhetalal{
	
	Tappu(char ch , int a){
		super("Cycle");
		System.out.println(ch+" "+a+"  Tappu class Constructor");
		
	}
}

public class TMKOC {
  public static void main(String[] args) {
	System.out.println("TMKOC start");
	
	Tappu t1 = new Tappu('A',500);  //Object
	          //Explicit Constructor call
	
	System.out.println("TMKOC End");
}
}
