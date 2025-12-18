package box7;

public class Ganesha {
  public static void main(String[] args) {

	  String str = "Soham";
	  String rev = "";
	  
	  System.out.println(str.length()); //5 
      System.out.println("------");
      System.out.println(str.charAt(0)); //S
      System.out.println(str.charAt(2)); //h
      System.out.println("---------");    
                      
                   //i<=str.length()-1
      for(int i=0; i<str.length(); i++)
      {
    	   rev = str.charAt(i)+rev;
      }
      
	  System.out.println(rev);		  
}
}
