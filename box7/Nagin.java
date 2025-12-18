package box7;

public class Nagin {
	public static void main(String[] args) {

		int a = 300;
		int b = 600;

		a = a + b;
		b = a - b;
		a = a - b;

		System.out.println("A value is " + a);
		System.out.println("B value is " + b);

	}
}
