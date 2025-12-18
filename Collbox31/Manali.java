package Collbox31;

import java.util.Vector;

public class Manali {
   public static void main(String[] args) {
	
	   Vector<Object> v1 = new Vector<Object>();
	   v1.add("SunGlasses");
	   v1.add(7000);
	   v1.add("Suit");
	   v1.add("Boots");
	   v1.add("Jacket");
	   v1.add("Jacket");
	   v1.add(true);
	   v1.add("Gloves");
	   v1.add(55.55);
	   v1.add("Food");
	   
	   System.out.println(v1);
	   System.out.println(v1.size());  //10
	   
	   System.out.println(v1.contains("Gloves")); //true
	   System.out.println(v1.contains("Camera")); //false
	   v1.remove("Food");
	   System.out.println(v1);
	   
	   v1.remove(0);
	   System.out.println(v1);
	   System.out.println("-----------");
	   System.out.println(v1.isEmpty()); //false
	   
	   v1.remove("Jacket");
	   v1.remove("Suit");
	   System.out.println(v1);
	   
	   System.out.println("------");
	   
	   v1.clear();
	   System.out.println(v1);
	   System.out.println(v1.isEmpty()); //true
	   
}
}
