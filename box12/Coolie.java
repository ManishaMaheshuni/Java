package box12;

public class Coolie {
   public static void main(String[] args) {
	
	   int[] arr ; //1 array Declaration
	   
	        arr = new int[6]; //2 array Creation
	              
	  int[] gd = new int[6];  //3 array Declaration and Creation
	 
	  System.out.println(gd[0]); //0
	  System.out.println(gd[1]); //0
	  System.out.println(gd[2]); //0
	  System.out.println(gd[3]); //0
	  System.out.println(gd[4]); //0
	  System.out.println(gd[5]); //0
	  
	  System.out.println("---------");
	   
	  gd[0]= 35;  //4 array initialization
	  gd[3]= 17;
	  gd[5]= 20;
	  
	  System.out.println(gd[0]); //35
	  System.out.println(gd[1]); //0
	  System.out.println(gd[2]); //0
	  System.out.println(gd[3]); //17
	  System.out.println(gd[4]); //0
	  System.out.println(gd[5]); //20
	  
	  //System.out.println(gd[6]); //ArrayIndexOutOfBoundsException  
}
}
