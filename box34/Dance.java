package box34;

import java.util.LinkedHashMap;
import java.util.Set;
import java.util.TreeMap;

public class Dance {
   public static void main(String[] args) {
	
	   TreeMap<Integer,String> lm = new TreeMap<Integer,String>();
	   lm.put(100, "Lavni");
	   lm.put(150, "Mujra");
	   lm.put(70, "BellyDance");
	   lm.put(90,"Zumba");
	   lm.put(180, "Salsa");
	   lm.put(195, "Salsa");
	   lm.put(220, "HipHop");
	   lm.put(220, "PoleDance");
	   
	   System.out.println(lm);
	   System.out.println(lm.get(90)); //Zumba
	 
	   System.out.println("----------");
	    Set<Integer> s = lm.keySet();
	   
	   for(Integer i1 : s) {
		   System.out.println(i1+" -->"+lm.get(i1));
	   }	      
	   
	   //LinkedHashMap  OutPut (Insertion Order is Maintained)
	   /*{100=Lavni, 150=Mujra, 70=BellyDance, 90=Zumba, 
	                 180=Salsa, 195=Salsa, 220=PoleDance} */
       
	   //-------------
	   //TeeMap OutPut(Natural sorting order)
	   /*{70=BellyDance, 90=Zumba, 100=Lavni, 150=Mujra,
	                   180=Salsa, 195=Salsa, 220=PoleDance} */

}
}
