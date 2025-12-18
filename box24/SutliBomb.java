package box24;

public class SutliBomb {
  public static void main(String[] args) {
	
	  byte age = (byte)315;  //data loss
	  System.out.println(age); //59 //wrong result
	  
	  System.out.println("------");
	  byte b1 = Byte.MAX_VALUE;
	  byte b2 = Byte.MIN_VALUE;
	  System.out.println(b1); //127
	  System.out.println(b2); //-128
	  
	  System.out.println("-----");
	  int i1 = Integer.MAX_VALUE;
	  int i2 = Integer.MIN_VALUE;
	  System.out.println(i1); //2147483647
	  System.out.println(i2); //-2147483648
	  
	 System.out.println("-----");
	 
	 float f1 = Float.MAX_VALUE;
	 float f2 = Float.MIN_VALUE;
	 System.out.println(f1); //3.4028235E38
	 System.out.println(f2); //1.4E-45
	 
	 System.out.println("-----");
	 
	 long l1 = Long.MAX_VALUE;
	 long l2 = Long.MIN_VALUE;
	 System.out.println(l1); //9223372036854775807
	 System.out.println(l2); //-9223372036854775808
	 
	 System.out.println("-----");
	 
	 double d1 = Double.MAX_VALUE;
	 double d2 = Double.MIN_VALUE;
	 System.out.println(d1); //1.7976931348623157E308
	 System.out.println(d2); //4.9E-324
	 
}
}
