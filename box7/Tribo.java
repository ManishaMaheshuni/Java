package box7;

public class Tribo {
  public static void main(String[] args) {
	  //Tribonacci series
	  int n1 = 0;
	  int n2 = 1;
	  int n3 = 2;
	  
	 int limit = 10;
	  
	  System.out.print(n1+" "+n2+" "+n3+" ");
	  
	  for(int i=4; i<=limit; i++) {
		  int n4 = n1+n2+n3;
		  System.out.print(n4+" ");
		  n1=n2;
		  n2=n3;
		  n3=n4;
	  }
}
}
