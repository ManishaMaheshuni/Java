package box32Coll;

import java.util.Stack;

public class Ben10 {
   public static void main(String[] args) {
	
	   Stack<Object> s1 = new Stack<Object>();
	   s1.add("Bread");
	   s1.push(786);
	   s1.push("Mona");
	   s1.push(true);
	   s1.push('A');
	   s1.push("Mukesh");
	   
	   System.out.println(s1); //[Bread, 786, Mona, true, A, Mukesh]
	   System.out.println(s1.pop()); //Mukesh
	   System.out.println(s1);
	   //[Bread, 786, Mona, true, A]
       
	   System.out.println("-------------");
	   System.out.println(s1.peek()); //A
	   System.out.println(s1); //[Bread, 786, Mona, true, A]
	   
	   System.out.println(s1.search('A')); //1
	   System.out.println(s1.search(true)); //2
	   System.out.println(s1.search("Mona")); //3
	   System.out.println("---------");
	   System.out.println(s1.empty()); // false
	   System.out.println(s1); //[Bread, 786, Mona, true, A]
	   s1.clear();
	   System.out.println(s1); //[]
	   System.out.println(s1.empty()); //true
	   
}
}
