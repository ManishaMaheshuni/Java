package box8;

public class Gulabo {
  public static void main(String[] args) {
	
	  String str = "Tere Naam";
	  int uCount=0;
	  int lCount=0;
	  System.out.println(str.length());
	  
	  for(int i=0; i<str.length(); i++) {
		  
		  char ch = str.charAt(i);
		  
		  if(ch>=65 && ch<=90) {
			  uCount++;
		  }else if(ch>=97 && ch<=122) {
			  lCount++;
		  }
	  }
	  
	System.out.println("Total Uppercase :"+uCount);  
	System.out.println("Total Lowercase :"+lCount);  
}
}
