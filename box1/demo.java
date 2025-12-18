package box1;

public class demo {
	
	static int count = 0;
	
	demo(){
		count++;
	}
	
	void details() {
		System.out.println(count);
	}
	public static void main(String[] args) {
		demo d1 = new demo();
		demo d2 = new demo();
		d1.details();
	}

}
