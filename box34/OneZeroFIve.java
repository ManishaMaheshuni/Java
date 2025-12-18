package box34;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class OneZeroFIve {
  public static void main(String[] args) {
	
	  LinkedHashSet<String> lh = new LinkedHashSet<String>();
	  lh.add("Baigan");
	  lh.add("Dragon");
	  lh.add("Mango");
	  lh.add("Apple");
	  lh.add("Cherry");
	  lh.add("Peach");
	  lh.add("Peach");
	  lh.add("Lichi");
	  lh.add("Lichi");
	  lh.add("Banana");
	  lh.add("Banana");
	  lh.add("Chickoo");
	  
	  System.out.println(lh);
	  //[Baigan, Dragon, Mango, Apple, Cherry, Peach, Lichi, Banana, Chickoo]

	  //LinkedHashSet maintains incertion order , duplicates are not allowed
	  System.out.println(lh.size()); //9
	  
	  System.out.println("---------");
	  
	  for(String str : lh) {
		  System.out.println(str);
	  }
	  
	  System.out.println("---*******----");
	  
	  Iterator i1 = lh.iterator();
	  
	  while(i1.hasNext()) {
		  System.out.println(i1.next());
	  }
}
}
