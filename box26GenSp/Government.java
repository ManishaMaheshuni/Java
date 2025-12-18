package box26GenSp;

public class Government {
   
	//generalized method   //Person p = new Student("Vivek",22,'M',53,8.03,"SPDC");
	void aadhaarCard(Person p) {
		System.out.println(p.name+" Will get aadhaar Card");
	}
	
	
	void scholarShip(Student s) {
		if(s.per >=70 ) {
			System.out.println(s.name+" is Eligible for ScholarShip");
		}else {
			System.out.println(s.name+" Ladki pe Kam , Padaye Pe dhayn Do");
		}
	}
	
	
	void taxPayment(Employee e) {
		if(e.sal*12 >=1200000) {
			System.out.println(e.name+" Should pay tax");
			System.out.println("Tax payable 18% is : "+e.sal*12*0.18+" /rs Only" );
		}else {
			System.out.println("Tax Dene Ke Zarurat Nahi hai..");
		}
	}
	
	
}
