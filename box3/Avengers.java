package box3;

public class Avengers {
	public static void main(String[] args) {

		int a = 28, b = 30;

		char ch = (a > b) ? 'A' : 'Z';
		System.out.println(ch);

		System.out.println("----------");

		int price = 1200;
		int bal = 1500;

		String res = (price <= bal) ? "Hai Bhai Karedunga" : "Me Gareeb Hu";
		System.out.println(res);

		System.out.println("---------");

		int ans = ('A' >= 'Z') ? 500 : 500;
		System.out.println(ans);

		System.out.println("-----------");

		int res2 = ("Vivek" == "vivek") ? (100 * 5) : (60 * 6 + 20);
		System.out.println(res2);

		System.out.println((70 >= 50) ? "Jay" : 900);
		
		boolean b1 = ("Sanath"=="Sanath")? true : false;
		System.out.println(b1);

	}
}
