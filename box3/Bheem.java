package box3;

public class Bheem {
  public static void main(String[] args) {
	
	  int i = 5;
	  int j = 3;
	  int k = (i+=j);
	  System.out.println(i+" "+j+" "+k);
	  
	  int m = (i+j+(k+=10));
	  System.out.println(m);
	  
	  int n = i++ - --j ;
	  System.out.println(n);
	  System.out.println("------");
	  
	  int p = k++ - m-- + m++ - j-- + i--;
	  System.out.println(p);
	  p+=150;
	  n*=5;
	  
	  System.out.println(i+" "+j+" "+k+" "+m+" "+n+" "+p);
}
}
