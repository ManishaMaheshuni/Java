package box7;

public class Bhel {
  public static void main(String[] args) {
	
	  String str = "MalAyaLAm";
	  String rev = "";
                      
                   //i<=str.length()-1
      for(int i=0; i<str.length(); i++)
      {
    	   rev = str.charAt(i)+rev;
      }
      
	  System.out.println("Reverse is "+rev);	
	  
	  if(str.equalsIgnoreCase(rev)) {       //or (str.equals(rev))
		  System.out.println(str+" is Palindrome");
	  }else {
		  System.out.println(str+" is Not-Palindrome");
	  }
}
}
