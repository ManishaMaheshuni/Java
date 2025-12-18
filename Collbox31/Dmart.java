package Collbox31;

import java.util.ArrayList;

public class Dmart {
   public static void main(String[] args) {
	
	   ArrayList<Object> a1 = new ArrayList<Object>();
	   a1.add("Batata");
	   a1.add("Kanda");
	   a1.add("Lasun");
	   a1.add("Sakhar");
	   a1.add("Sakhar");
	   a1.add("Moong");
	   a1.add("Chana");
	   a1.add(900);
	   a1.add(null);
	   a1.add("Tandul");
	   a1.add("Vange");
	   a1.add("Tamata");
	   a1.add("Eggs");
	  	   
	   System.out.println(a1);
	   a1.set(2, "Aal");
	   //replace the element with the newly added element 
	   System.out.println(a1);
	   a1.add(1,"Kakdi");
	   //add element in between , other elements are shifted
	   System.out.println(a1);
	   
	   System.out.println("----------");
	  // [Batata, Kakdi, Kanda, Aal, Sakhar, Sakhar, Moong, Chana, 900, null, Tandul, Vange, Tamata, Eggs]
			  
	   System.out.println(a1.get(0)); //Batata
	   System.out.println(a1.get(3)); //Aal
	   System.out.println(a1.indexOf("Vange")); //11
	   System.out.println(a1.indexOf("Kakdi")); //1
	   System.out.println(a1.indexOf("Aal")); //3
	   
	   System.out.println("-------");
	   System.out.println(a1.indexOf("Sakhar"));//4
	   System.out.println(a1.lastIndexOf("Sakhar")); //5
}
}
