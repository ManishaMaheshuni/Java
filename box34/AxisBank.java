package box34;

class Account{
	
	private static Account obj; 
	
	private Account(){  //Constructor
		System.out.println("AXis-Acc Created");
	}
	
	//helper method
	public static void createObject() {
		if(obj == null) {
			obj = new Account();  //Object
		}else {
			System.out.println("Account Already Exists");
		}
	}
}

public class AxisBank {
   public static void main(String[] args) {
	System.out.println("Bank start");
	
	   //Account a1 = new Account(); //CTE constructor is private	
	Account.createObject();
	Account.createObject();
	Account.createObject();
	Account.createObject();
	
	System.out.println("Bank End");
}
}
