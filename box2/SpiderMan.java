package box2;

public class SpiderMan {
   public static void main(String[] args) {
	
	   int m = 80; 
	   int n = (m+=60)+(5*4);
	   System.out.println(n);
	   
	   int r = (n-=15)+(m/=10);
	   System.out.println(r);
	   
	   int a = (m+n)+(r*=2);
	   System.out.println(a);
	   
	   int b = (a/=5)+(r-=10);
	   System.out.println(b);
	   int c = (m+n+r+a+b);
	   System.out.println("-------");
	   System.out.println(c);
}
}
