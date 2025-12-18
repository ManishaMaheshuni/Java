package box3;

public class Chatri {
  public static void main(String[] args) {
	
	  int a = 200;
	  int b = 500;
	  int c = 70;
	   int d = 90;
	   
	   int max = (a>b)? ((a>c)? ((a>d)?a:d) : ((c>d)?c:d))  :
		                        ((b>c)?((b>d)?b:d) : ((c>d)?c:d));
	   System.out.println(max);
}
}
