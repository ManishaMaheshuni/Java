package box29AT;
                     //Is -a realtionship ,Inheritance
public class SBIBank implements ATM1,ATM2,ATM3{

	 int totalBal;
	
	@Override
	public void deposit(int amt1) {
		if(amt1 >0) {
			totalBal+=amt1;    //totalBal=totalBal+amt1;
			System.out.println(amt1+" Deposited Successfully");
		}else {
			System.out.println("Enter valid Amount");
		}
	}

	@Override
	public void withdraw(int amt2) {
		if(amt2 <= totalBal && amt2>0) {
			totalBal-=amt2; // totalBal = totalBal-amt2;
			System.out.println(amt2+" withdraw Successful");
		}else {
			System.out.println("Tera Bap Chod ke Gaya Tha ke Tere Ma..");
		}
	}

	@Override
	public void checkBal() {
		System.out.println("Total Available Bal is "+totalBal);
	}

}
