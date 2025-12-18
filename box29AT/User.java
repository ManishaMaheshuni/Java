package box29AT;

public class User {
   public static void main(String[] args) {
	
	   ATM1 u1 = new SBIBank(); //Upcasting
	   u1.checkBal();
	   u1.deposit(12000);
	   u1.withdraw(3000);
	   u1.checkBal();
	   u1.deposit(15000);
	   u1.checkBal();
	   
	   System.out.println("---------");
	   
	   ATM2 u2 = new SBIBank();
	   u2.checkBal();
	   u2.deposit(50000);
	   u2.checkBal();
	   u2.withdraw(5000);
	   u2.deposit(-7000);
	   u2.deposit(3000);
	   u2.checkBal();
}
}
