package box9;

public class WhitePasta {
  public static void main(String[] args) {
	//program to find number of spaces
	  String str = "Om Shanti Om";
	  int sCount=0;
	  
	  for(int i=0; i<str.length(); i++) {
		  char ch = str.charAt(i);
		  if(ch == ' ') {
			  sCount++;
		  }
	  }
	  
	  System.out.println("Total Spaces are "+sCount);
}
}
