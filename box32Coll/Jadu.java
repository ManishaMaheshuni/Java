package box32Coll;

import java.util.ArrayList;

public class Jadu {
   public static void main(String[] args) {
	
	   Integer i1 = new Integer(70);
	   //or
	   Integer i2 = 95;
	   System.out.println(i1); //70
	   System.out.println(i2); //95
	   //we get data as toString() is Inernally Overridden
	   
	  System.out.println("------");
	  
	  ArrayList<Object> a1 = new ArrayList<Object>();
	  a1.add(800);
	  a1.add(true);
	  a1.add('A');
	  a1.add(55.55);
	  a1.add("Sagar");
	  
	  System.out.println(a1);
	  //[800, true, A, 55.55, Sagar]
	  
	  //boxing
	  int n1 = 420;  //primitive
	  Integer n2 = new Integer(n1);   //non-primitive   
	  System.out.println(n2); //420 //Integer Wrapper class
	  
      System.out.println("----------");
      
      Character c1 = new Character('A');
      char c2 = c1;
      System.out.println(c2); //unBoxing
      
}
}
