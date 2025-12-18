package box9;

public class Chandani {
		
  public static void main(String[] args) {
	//WAJP to count numbers of Words in a given string
	  String str = "    Kis    kisko Pyar Karu   Hello";
	  int wCount;
	  
	  
	  if(str.charAt(0)!=' ') {
		   wCount=1;
	  }else {
		 wCount=0;
	  }
	  
	  for(int i=0; i<str.length()-1; i++) {
		   
		  if(str.charAt(i)==' ' && str.charAt(i+1)!=' ') {
			  wCount++;
		  }	 
	  }
	  
	  System.out.println("Total Words :"+wCount);
}
}
