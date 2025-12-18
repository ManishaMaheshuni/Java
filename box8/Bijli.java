package box8;

public class Bijli {
	
	//3 with return type without parameter method
	public static int babuRao() {
	   return 150;
	}
	
  public static void main(String[] args) {
	System.out.println("Main start");
	
	System.out.println(babuRao()); //150
	//directly printing the returned value
	
	int res = babuRao();  
	System.out.println(res); //150
	//storing the returned value in another var then printing
	
	System.out.println("-----");
	
	int ans = babuRao()+babuRao()+babuRao();
	System.out.println(ans); //450
	
	System.out.println("Main End");
}
}
