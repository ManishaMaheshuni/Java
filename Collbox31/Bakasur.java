package Collbox31;

import java.util.ArrayList;
import java.util.Vector;

public class Bakasur {
   public static void main(String[] args) {
	
	   ArrayList<Object> bag1 = new ArrayList<Object>();
	   bag1.add("Arjun");
	   bag1.add("Puneet");
	   bag1.add("Dolly");
	   bag1.add("Jogindar");
	   
	   Vector<Object> bag2 = new Vector<Object>();
	   bag2.add(786);
	   bag2.add(false);
	   bag2.add("Urfi");
	   bag2.add("Elvish");
	   
	  bag2.addAll(bag1);
	  
	   System.out.println(bag2); 
	   //[786, false, Urfi, Elvish, Arjun, Puneet, Dolly, Jogindar]
	   bag2.add(2,"Yadav");
	   
	   System.out.println(bag2);
	   //[786, false, Yadav, Urfi, Elvish, Arjun, Puneet, Dolly, Jogindar]
	   
	   bag2.remove("Yadav");
	   bag2.add(0,"Orry");
	   System.out.println(bag2);
	   System.out.println(bag2.containsAll(bag1)); //true
	   System.out.println("-----------");
	   bag2.removeAll(bag1);
	   System.out.println(bag2);
	   //[Orry, 786, false, Urfi, Elvish]
	   
	   System.out.println("-----------");
	  System.out.println(bag2.containsAll(bag1));

	   
}
}
