package box31;

public class Ben10 {
  public static void main(String[] args) {
	
	  Ben10 b1 = new Ben10();
	  System.out.println(b1.hashCode()); //1706234378
	  
	  Ben10 b2 = new Ben10();
	  System.out.println(b2.hashCode()); //1867750575
	  
	  System.out.println("-----------");
	  
	  String s1 = "Java";
	  String s2 = "Java";
	  String s3 = "SQL";
	  System.out.println(s1.hashCode()); //2301506
	  System.out.println(s2.hashCode()); //2301506
	  System.out.println(s3.hashCode()); //82350
	  //s1 and s2 is a string literal present in string constant pool , 
	   //as the data is same it refers to same object
	  //so we get the same hascode values for both s1 and s2
	 
}
}
