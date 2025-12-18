package box34;

import java.util.TreeSet;

public class NeedCharger {
   public static void main(String[] args) {
	
	   TreeSet<Character> t1 = new TreeSet<Character>();
	   t1.add('X');
	   t1.add('Y');
	   t1.add('A');
	   t1.add('A');
	   t1.add('A');
	   t1.add('C');
	   t1.add('B');
	   t1.add('H');
	   t1.add('Y');
	   t1.add('a');
	   t1.add('z');
	   t1.add('g');
	   t1.add('P');
	   t1.add('N');
	   System.out.println(t1);
	   //[A, B, C, H, N, P, X, Y, a, g, z]
}
}
