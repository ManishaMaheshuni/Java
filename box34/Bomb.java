package box34;

import java.util.HashMap;
import java.util.Map;

public class Bomb {
  public static void main(String[] args) {
	
	  Map<Integer,String> m1 = new HashMap<Integer, String>();
	  m1.put(500,"Sagar");
	  m1.put(505, "Kaustubh");
	  m1.put(509, "Yadav");
	  m1.put(510, "Suyash");
	  m1.put(503, "Hrushikesh");
	  m1.put(420, "Mukesh");
	  m1.put(786, "Mukesh");
	  m1.put(500, "Savita");
	  m1.put(512,"Vedant");
	  m1.put(512,"Gangubai");
	  
	  System.out.println(m1);
	  /* {512=Gangubai, 786=Mukesh, 500=Savita, 
	  420=Mukesh, 503=Hrushikesh, 505=Kaustubh, 
			  509=Yadav, 510=Suyash} */
	  
	  System.out.println(m1.size());  //8 total 8 entries
	  
	  
	  
	  
	
}
}
