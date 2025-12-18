package box9;

public class BumbleBee {
	
	public static boolean isPrime(int num) {
		
		if(num<=1) {
			return false;
		}
		
		for(int i=2; i<num ; i++)
		{
			if(num%i == 0 ) {
				return false;
			}
		}
		
		return true;
	}
		
	public static void main(String[] args) {
	  System.out.println("Main start");
	//WAJP to print prime numbers from 1 to n 
	  int n = 15;
	 
	for(int i=1; i<=n; i++) {
		 if(isPrime(i)) {
			 System.out.println(i+" is Prime");
		 }
	}
	  System.out.println("Main End");
	}
}
