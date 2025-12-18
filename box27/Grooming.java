package box27;

public class Grooming {
   public static void main(String[] args) {
	
	   String str = "Mango";
	   String rev = "";
	   System.out.println(str.charAt(0)); //M
	   System.out.println(str.charAt(1)); //a
	   System.out.println(str.charAt(2));
	   System.out.println(str.charAt(3));
	   System.out.println(str.charAt(4));
	   
	   System.out.println("----------");
	   
	   for(int i=0; i<str.length(); i++) {
		   rev = str.charAt(i)+rev;
	   }
	   
	   System.out.println("Reverse is "+rev);
	   
}
}
