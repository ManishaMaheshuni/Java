package box2;

public class DoMinute {
   public static void main(String[] args) {
	System.out.println("Main start");
	
	int a = 20;
	int b = 60;
	int c = 80;
	
   System.out.println((a+b)>=50  && ("Shivam"=="Ajeet")); //false
   System.out.println( 50>70  || 'a'==97); //true
   System.out.println( true && (('A'+'A') == 130)); //true
   System.out.println( false && false); //false
    System.out.println("------------------------------");
    System.out.println( 'A'==420 || (100 == ('A'+35))); //true
    System.out.println((50*6/5+600*4+120+5)<=(5600+80)  && ('a'+100)>=250); //false
    System.out.println( (30+80*5+20+20*50/45)==5540  ||  'Z'<=(120+50) );
    
    System.out.println("------------------");
    System.out.println(   true || false); //true
    System.out.println(   false && true ); //false
    System.out.println(   'A'==65 || 'Z'==700); //true
    System.out.println(  ! (true || (55.56>=55.55) )  );  //false
   System.out.println(    ! true); //false
   System.out.println(   ! (false && false) ); //true
   System.out.println("---------------");  
   System.out.println( !("Jahid"=="Jahid")); //false
  
   System.out.println( ++a > 20); //true
	System.out.println("Main End");
}
}





