package box32Coll;

import java.util.LinkedList;
import java.util.Vector;

class Student{
	
	String name;
	int roll ;
	double per;
	
	public Student(String name, int roll, double per) {
		this.name = name;
		this.roll = roll;
		this.per = per;
	}
	
	@Override
	public String toString() {
		return "Student name:"+name+" Roll no: "+roll+" Percntage :"+per;
	}
}

public class JayHind {
  public static void main(String[] args) {
	
	  Student s1 = new Student("Satyam",20,85.78);
	  Student s2 = new Student("Sahil",25,95.03);
	  Student s3 = new Student("Yadav",45, 35.50);
	  Student s4 = new Student("Kaustubh",72, 70.30);
	  Student s5 = new Student("Ajeet",420, 99.99);
	  
	  LinkedList<Student> l1 = new LinkedList<Student>();
	  l1.add(s1);
	  l1.add(s2);  //or l1.add(new Student("Sahil",25,95.03));
	  l1.add(s3);
	  l1.add(s4);
	  l1.add(s5);
	  
	  System.out.println(l1);
	  
	  System.out.println("-----------");
	  
	  for(Student sn : l1) {
		  System.out.println(sn);
	  }	
	  
	 
}
}
