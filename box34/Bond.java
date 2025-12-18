package box34;

import java.util.HashMap;

public class Bond {
  public static void main(String[] args) {
	
	  HashMap<Object,Object> hm = new  HashMap<Object,Object>();
	  hm.put("Mukesh", "Mamta");
	  hm.put(500, 'A');
	  hm.put(true, 55.55);
	  hm.put(null, "Sagar");
	  
	   System.out.println(hm); 
	   //{null=Sagar, 500=A, Mukesh=Mamta, true=55.55}
	   System.out.println(hm.get("Mukesh")); //Mamta
	   System.out.println(hm.get(null)); //Sagar
	   System.out.println("------------------");
	   
	   System.out.println(hm.size()); //4
	   System.out.println(hm.containsKey(500)); //true
	   System.out.println(hm.containsKey(786)); //false
	   System.out.println(hm.containsKey("Mukesh")); //true
	   System.out.println("--------------");
	   System.out.println(hm.containsValue('A')); //true
	   System.out.println(hm.containsValue("Mamta")); //true
	   System.out.println(hm.containsValue("Savita")); //false
	   System.out.println("-------");
	   
	   hm.remove(500); 
	   System.out.println(hm);
	   //{null=Sagar, Mukesh=Mamta, true=55.55}
	   
	   System.out.println(hm.isEmpty()); //false
	   System.out.println("------------");
	   
	   hm.clear();
	   System.out.println(hm); //{}
	   System.out.println(hm.isEmpty());  //true
	                                 //key -->Object
	                                  //value--> Object
}         
}
