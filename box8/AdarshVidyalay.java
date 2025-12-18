package box8;

public class AdarshVidyalay {

	public static void per(double eng, double hin, double mar, 
			                        double sci, double math, double ss) {
		double res = ((eng + hin + mar + sci + math + ss) / 600) * 100;
		System.out.println("Percenatge of Student is " + res);
	}

	public static void main(String[] args) {
		System.out.println("Main start");
		
		per(77,80,80,52,65,71);
		per(80,77,85,95,90,91);
		
		System.out.println("Main End");
	}

}
