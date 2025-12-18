package box31;

class MotuPatlu{
	
	int n ;

	public MotuPatlu(int n) {
		this.n = n;
	}	
}

public class Pogo {
  public static void main(String[] args) {
	
	  MotuPatlu m1 = new MotuPatlu(500); //non-String object 1
	  MotuPatlu m2 = new MotuPatlu(500); //non-String object 2
	  
	  System.out.println(m1.equals(m2)); //false
	  
	  System.out.println("---------");
	    
	  String s1 = new String("750"); //String Object 1
	  String s2 = new String("750");  //String Object 2
	  System.out.println(s1.equals(s2)); //true
	  
	  System.out.println("-----------");
	  
	  MotuPatlu m3 = new MotuPatlu('A');
	  System.out.println(m3.hashCode()); //1867750575
	  
	  System.out.println("-----------");
	  
	  String s3 = new String("A");
	  System.out.println(s3.hashCode()); //65
	  String s4 = new String("Z");
	  System.out.println(s4.hashCode()); //90
	  
}
}
