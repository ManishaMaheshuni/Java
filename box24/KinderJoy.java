package box24;

public class KinderJoy {
   public static void main(String[] args) {
	
	   double d1 = 50; //widening
	   System.out.println(d1);
	   
	   double d2 =(double) 40;
	   System.out.println(d2);
	   
	   //widening happens implicity , 
	      //but we can do it explicitly also
	   
	  int a = (int)75.55; //narrowing
	  System.out.println(a); //75
	  //narrowing will not happen implicitly 
	 // we have to do it explicitly
}
}
