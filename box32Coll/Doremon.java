package box32Coll;

import java.util.HashSet;
import java.util.Set;

public class Doremon {
   public static void main(String[] args) {
	                          
	Set<Object> s1 = new HashSet<Object>(); //Upcasting
	s1.add("Ajay");
	s1.add("TunTun");
	s1.add("Kaliya");
	s1.add("Sagar");
	s1.add("Sagar");
	s1.add("Sagar");
	s1.add("Prajakata");
	s1.add(800);
	s1.add(800);
	s1.add('A');
	s1.add("Sahil");
	s1.add("Sahil");
	s1.add("Sayli");
	s1.add("Raj");
	s1.add("Umiko");
	
	System.out.println(s1);
	//[800, A, Sahil, Sagar, Umiko, Prajakata, Sayli, Raj, TunTun, Ajay, Kaliya]
   //inertion order is not maintained
	//duplication is not allowed
	
	
	
}
}
