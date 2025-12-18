package box16;

public class Thuk {
	
	static String brand;  //static global variable
     	int price;    //non-static global variable
	
	static {   //static block 1
		System.out.println("A..Inside Static block 1");
		brand= "Vimal";
	}
	
	{   //non-static block 1
		System.out.println("B..Non-Static block 1");
		price= 25;
	}
	
	
	Thuk(){   //Constructor
		brand = "RupaBedi";
		price =8;
	System.out.println("Thuk Constructor..");	
	}
	
   public static void main(String[] args) {
	System.out.println("C..Main start");
	
	Thuk t1 = new Thuk(); //Object 1
	System.out.println(t1.brand);
	System.out.println(t1.price);
	
	System.out.println("------");
	Thuk t2 = new Thuk(); //Object 2
	System.out.println("------");
	Thuk t3 = new Thuk(); //Object 3
	
	System.out.println("D..Main End");
  }
   
   static {   //static block 2
		System.out.println("E..Inside Static block 2");
		brand= "Gaichaap";
	}
   
    {   //non-static block 2
		System.out.println("F..Non-Static block 2");
		price= 10;
	}
   
}
