package box32Coll;

import java.util.ArrayList;
import java.util.Collections;

public class Dhollakpur {
  public static void main(String[] args) {
	 
	  ArrayList<Integer> a1 = new ArrayList<Integer>();
	  a1.add(50);
	  a1.add(72);
	  a1.add(69);
	  a1.add(45);
	  a1.add(88);
	  a1.add(420);
	  a1.add(12);
	  a1.add(5);
	  a1.add(18);
	  
	  System.out.println(a1);
	  System.out.println("-----");
	  
	  Collections.sort(a1);
	  
	  System.out.println(a1);
	  Collections.reverse(a1);
	  
	  System.out.println(a1);
	  
	  
	  
}
}
