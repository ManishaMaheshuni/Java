package Collbox31;

import java.util.Collections;
import java.util.Vector;

public class Games {
   public static void main(String[] args) {
	
	 Vector<String> v1 = new Vector<String>();
	 v1.add("PubG");
	 v1.add("GTA5");
	 v1.add("Valorant");
	 v1.add("COC");
	 v1.add("MineCraft");
	 v1.add("HitMan");
	 v1.add("Mario");
	 v1.add("CandyCrush");
	 v1.add("SubwaySurf");
	 
	 //for each loop
	 for(String  str : v1) {
		 System.out.println(str);
	 }
	 System.out.println("-------");
	 
	 Collections.reverse(v1); //reverse
	 
	//for each loop
		 for(String  str : v1) {
			 System.out.println(str);
		 }
}
}
