package box7;

public class Chintamani {
public static void main(String[] args) {
	
	int num = 87578;
	int temp = num;
	  int rev = 0;
	  
	  while(num != 0)
	  {
		 int rem = num%10;
		    rev = (rev*10)+rem;
		    num=num/10;     //num/=10;
	  }
	  
	 System.out.println("Reverse is :"+rev); 
	 
	 if(temp == rev) {
		System.out.println(temp+" is Palindrome"); 
	 }else {
		 System.out.println(temp+" is NOT-Palindrome");  
	 }
}	
	
}
