package box31;

public class MockTest {
   public static void main(String[] args) {
	
	  String str = "Software Engineer";
	  System.out.println(str.length()); //17
	  System.out.println(str.charAt(0)); //S
	  System.out.println(str.charAt(2)); //f
	  System.out.println(str.charAt(5)); //a
	  System.out.println(str.contains("Soft")); //true
	  System.out.println(str.contains("neer")); //true
	  System.out.println(str.toUpperCase()); //SOFTWARE ENGINEER
	  System.out.println(str.toLowerCase()); //software engineer
	  System.out.println(str.indexOf("t")); //3
	  System.out.println(str.indexOf("E")); //9
	  System.out.println(str.indexOf("e")); //7
	  System.out.println(str.lastIndexOf("e")); //15
	  System.out.println(str.indexOf("e", 8)); //14
	  
	  System.out.println("--------------");
	  System.out.println(str.endsWith("er")); //true
	  System.out.println(str.endsWith("ineer")); //true
	  System.out.println(str.isEmpty()); //false
	  
	  System.out.println("------------");
	  
	  String s1 ="hamein sakht zaroorat thi… stunn…"
	  		+ " stunn hota sabi ke paas hai… sab chupa ke rakte hai… detaa koi nai";
	  	 
	 String s2 =  s1.replaceAll("stunn","Dhan");
	  
	  System.out.println(s2);
	  
	  System.out.println("------");
	  
	  System.out.println(str.substring(5)); //are Engineer
	  System.out.println(str.substring(3)); //tware Engineer
	  System.out.println(str.substring(10)); //ngineer
	  System.out.println(str.substring(4, 12)); //ware Eng
	   
	  
	  System.out.println("-----------------");
	  
	  String n1 = "Suyash";
	  String n2= "Suyash";
	  String n3 = "Hrushikesh";
	  System.out.println(n1.equals(n2)); //true
	  System.out.println(n1==n2); //true
	  //as n1 and n2 are stored in String Constant pool it referes to 
	   //same Object hence == operator will give true as a result when compared
	  System.out.println(n1.equals(n3)); //false
	  
}
}
