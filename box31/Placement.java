package box31;

public class Placement {
   public static void main(String[] args) {
	
	String str = new String("Satyam");
	str.concat("Urvashi");	
	System.out.println(str);  //Satyam
	//String is Immutable
	
	//storing in diff Variable 
	String m = "Hrushikesh".concat("Urfi");
	System.out.println(m); //HrushikeshUrfi	
	System.out.println("-------");
	
	//StringBuffer is Mutable
	StringBuffer s1 = new StringBuffer("Sahil");
	s1.append("Sayali");
	System.out.println(s1); //SahilSayali
	
	System.out.println("-----------");
	
	//StringBuilder is also Mutable
	StringBuilder s2 = new StringBuilder("Harsad");
	s2.append("DinchakPooja");
	System.out.println(s2); //HarsadDinchakPooja
	
}
}
