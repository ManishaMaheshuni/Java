package box14;

public class Shantabai {
	
      String s = "Lala";  //non-static global var
	static  int n = 420;  //static global var
	
   public static void main(String[] args) {
	  System.out.println("S start");
	  
	 String s = "Baburao";  //local var
	 int n = 786;  //local var
	 System.out.println(); 
	  
	 System.out.println(s);
	 System.out.println(n);  //accessing locla var
	 System.out.println("----------");
	     //accessing global var
	 System.out.println(new Shantabai().s);
	 System.out.println(Shantabai.n);
	  System.out.println("S End");
}
}
