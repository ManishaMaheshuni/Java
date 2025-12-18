package box3;

public class ShinChan {
   public static void main(String[] args) {
	
	   int m = 8;
	   int n = 5 ;
	   int p = m++ - --n + --m ;
	   int q = p++ - --n + m--;
	   int r = (m+n+p+q);	   
	   m++;
	   n--;
	   q+=100;
	   r-=20;
	   System.out.println(m+" "+n+" "+p+" "+q+" "+r);
}
}
