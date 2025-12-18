package box31;

//2 After Overriding hashCode()
class KitKat{
	
	char ch ;

	public KitKat(char ch) {
		this.ch = ch;
	}
	
	@Override
	public int hashCode() {
		return 143;
	}
}

public class Nestle {
  public static void main(String[] args) {
	System.out.println("Main start");
	
	KitKat k1 = new KitKat('A');
	System.out.println(k1.hashCode()); //143
	
	System.out.println("---------");
	KitKat k2 = new KitKat('C');
	System.out.println(k2.hashCode()); //143
	
	System.out.println("Main End");
}
}
