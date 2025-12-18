package Collbox31;

import java.util.ArrayList;

public class GuptaPanWale {
 public static void main(String[] args) {
	
	 ArrayList<String> a1 = new ArrayList<String>();
	 a1.add("Vimal");
	 a1.add("Chuna");
	 a1.add("Bedi");
	 a1.add("Pan");
	 a1.add("Old Monk");
	 a1.add("Ganja");
	 a1.add(null);
	 
	 System.out.println(a1);
	 a1.add(2,"Gaichap");
	 System.out.println(a1);
	 a1.remove("Vimal");
	 a1.remove("Bedi");
	 System.out.println(a1);
	 //shifting of elements is taking place
	 
}
}
