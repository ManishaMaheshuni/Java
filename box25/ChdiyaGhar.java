package box25;

class Animal{
	
	void sound() {
		System.out.println("All animmal makes sound");
	}
}

class Dog extends Animal{
	
	@Override
	void sound() {
		System.out.println("Bhaww  Bhaww..");
	}
}

class Cat extends Animal{
	
	@Override
	void sound() {
		System.out.println("Meow..Meoww..");
	}
}

class Snake extends Animal{
	
	@Override
	void sound() {
		System.out.println("Hiss Hisss..");
	}
}

public class ChdiyaGhar {
  public static void main(String[] args) {
	
	  Animal a1 = new Cat();  //Upcasting
	  a1.sound(); //Meow..Meoww..
	  
	  System.out.println("-----");
	  
	  Animal a2 = new Dog();  //Upcasting
	  a2.sound(); //Bhaww  Bhaww..
	  
	/*when there is Overriding the sub class Overridden 
	                method only will get executed */ 
}
}
