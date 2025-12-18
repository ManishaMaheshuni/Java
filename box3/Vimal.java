package box3;

public class Vimal {
  public static void main(String[] args) {
	
	  int n = 5;
	  int m = 10;
	  int a = n++ - --m + m++ + n-- + 100;
	  int b = n-- - m++ + a++ - --m + a++;
	  int c = b-- - m++ - --n + b++ + n--;
	  int z = (n+=m)+ (a-=b)+(c*=2);
	  c++;
	  b--;
	  z+=500;
	  
	  System.out.println(n+" "+m+" "+a+" "
	                          +b+" "+c+" "+z);	  
}
}
