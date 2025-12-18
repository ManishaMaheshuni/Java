package box24;

public class Shaitan {
  public static void main(String[] args) {
	
	  double d2 = 70;
	  //wideing will happen implicitly
	  
	 // int a = 56.66; //CTE //narrowing
	  
	  float f1 = 987654345678L; //wideing
	  System.out.println(f1); //9.876543E11
	   
	   System.out.println("--------");
	   
	   long l1 = 57876543456789L;
	   float f2 = l1;
	   System.out.println(f2); //5.7876542E13
	   
	   
	   System.out.println("-------");
	   
	   float f3 = 7654345678987654456789987676545678f;
	   System.out.println(f3); //7.6543454E33
}
}
