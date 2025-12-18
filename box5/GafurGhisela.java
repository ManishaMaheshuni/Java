package box5;

import java.util.Scanner;

public class GafurGhisela {
 public static void main(String[] args) {
	System.out.println("Main start");
	
   Scanner sc = new Scanner(System.in); //Object
   
   System.out.println("Enter your Name");
   String n = sc.next();
   
   System.out.println("Enter Your Age");
   int age = sc.nextInt();
   
   System.out.println("Enter Gender");
   char gen = sc.next().charAt(0);
   
   System.out.println("Enter Percenatge");
   double per = sc.nextDouble();
	
	System.out.println("---------");
	System.out.println("Name is "+n);
	System.out.println("Age is "+age);
	System.out.println("Gender is "+gen);
	System.out.println("Percenatge is "+per);
	
	System.out.println("Main End");
}
}
