package box34;

import java.util.Set;
import java.util.TreeMap;

class Person {
	
	String name;
	int age;
	char gen;
	String dob;
	
	public Person(String name, int age, char gen, String dob) {
		this.name = name;
		this.age = age;
		this.gen = gen;
		this.dob = dob;
	}
	
	@Override
	public String toString() {
		return "Person name is "+name+" Age is "+age
				+" Gender is "+gen+" DOb is "+dob;
	}
}

public class GovAadharCard {
  public static void main(String[] args) {
	System.out.println("Gov Start");
	
	Person p1 = new Person("Vinayak",22,'M',"17th June");
	Person p2 = new Person("Sumit",22,'M',"19th June");
	Person p3 = new Person("Raj",21,'M',"29th Feb");
	Person p4 = new Person("Sagar",24,'M',"30th Sept");
	Person p5 = new Person("Ajeet",23,'M',"7th July");
	Person p6 = new Person("Vedant",22,'M',"11th Nov");
	Person p7 = new Person("Vedant",21,'M',"15th Oct");
	Person p8 = new Person("Vivek",22,'M',"28th Dec");
	
	TreeMap<Long, Person>  tm = new TreeMap<Long, Person>();
	tm.put(4375L, p1);
	tm.put(1234L, p2);
	tm.put(4518L, p3);
	tm.put(5259L, p4);
	tm.put(6725L, p5);
	tm.put(9215L, p6);
	tm.put(9506L, p7);
	tm.put(4929L, p8);
	
	System.out.println(tm);
	
	System.out.println("-------");
	
	Set<Long> s = tm.keySet();
	
	for(Long  ln : s) {
		System.out.println(ln+" --> "+tm.get(ln));
	}
	
	System.out.println("Gov End");
}
}
