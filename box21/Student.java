package box21;

public class Student {  //step 1 public class
  
	//step 2 private attributes
	private String name; //private non-static global var
	private int rollno;
	private double per;
	
	public Student(String name, int rollno, double per) {
		this.name = name;
		this.rollno = rollno;
		this.per = per;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

	public double getPer() {
		return per;
	}

	public void setPer(double per) {
		this.per = per;
	}
}
