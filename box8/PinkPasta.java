package box8;

public class PinkPasta {
  public static void main(String[] args) {
	
	  String str = "Pink    Pasta @@ 887";
	  int uCount=0;
	  int lCount=0;
	  int nCount=0;
	  int sCount=0;
	  System.out.println(str.length());
	  
	  for(int i=0; i<str.length(); i++) {
		  
		  char ch = str.charAt(i);
		  
		  if(ch>='A' && ch<='Z') {
			  uCount++;
		  }else if(ch>='a' && ch<='z') {
			  lCount++;
		  }else if(ch>='0'  && ch<='9') {
			  nCount++;
		  }else{
			 sCount++;  
		  }
	  }
	  
	System.out.println("Total Uppercase :"+uCount);  
	System.out.println("Total Lowercase :"+lCount);
	System.out.println("Total Numbers:"+nCount);
	System.out.println("Total Specail chars :"+sCount);
}
}
