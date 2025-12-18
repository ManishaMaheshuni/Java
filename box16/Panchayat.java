package box16;

public class Panchayat extends Object {

	{ // non-static block 1
		System.out.println("A..Aur Karo Meeting Meeting");
	}

	{ // non-static block 2
		System.out.println("B..Gajab Bejati hai....");
	}
	
	Panchayat(){ //constructor
		System.out.println("C..Inside Panchayat Constructor");
	}

	public static void main(String[] args) {
		System.out.println("D..Main start");

		Panchayat p1 = new Panchayat();  //Object 1
		System.out.println("------");
		Panchayat p2 = new Panchayat();  //Object 2
		System.out.println("------");
		Panchayat p3 = new Panchayat();  //Object 3
			
		System.out.println("E..Main End");
	}
	
	{ // non-static block 3
		System.out.println("F..Rinkiya Ke papa..");
	}
}
