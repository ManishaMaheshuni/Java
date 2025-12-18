package box31;

import java.util.Arrays;

public class Sholey {
  public static void main(String[] args) {
	
	  String str = "Basanti in kutto ke saamne mat nachna";
	  
	  String[] arr = str.split(" ");
	  
	  System.out.println("----------");
	  
	  for(String n : arr) {
		  System.out.println(n);
	  }
	    
	  System.out.println("---------");
	  
	  System.out.println(Arrays.toString(str.split(" ")));
}
}
