package box23;

class Animal{
	
	void eat() {
		System.out.println("all prani eat food");
	}
	
	void drink() {
		System.out.println("all animals drink H2o");
	}
	
	void sleep() {
		System.out.println("all animals rest");
	}
	
	void breath() {
		System.out.println("all animals breath o2");
	}
	
	void sound() {
		System.out.println("all animals make sound");
	}
}


class Dog extends Animal {
	
	@Override
	void sound() {
		System.out.println("Baww..Bawww..");
	}
}

class Cat extends Animal {
	
	@Override
	void sound() {
		System.out.println("Meoww..Meoww..");
	}
}

class Snake extends Animal {
	
	@Override
	void sound() {
		System.out.println("hiss..Hisss..");
	}
}

class Lion extends Animal {
	
	@Override
	void sound() {
		System.out.println("Roooar ..Roooar");
	}
}

public class RaniBaug {
  public static void main(String[] args) {
	
	  Animal a1 = new Lion(); //Upcasting
	  a1.sound(); 
	  a1.eat();
	  a1.sleep();
	  
	
	  
}
}
