package box12;

public class Dubai {
	
  public static void main(String[] args) {
	
	  String[] burjK = {"Shikh","Aarya","Nora","Shivam"
			  ,"Jacquline","Zahid","SRK","KaranJohar","Kaustubh","Rakhi",
			  "Dolly","Vivek","Sunny","Sandeep","Orry","Sufiyan","Virat",
			  "Vicky","Suhani","Prashant","Urfi"};
	  
	  System.out.println(burjK.length); //21;
	  
	//  System.out.println(burjK[2]); //Nora
	//  System.out.println(burjK[3]); //Shivam
	  
	  System.out.println("-------");
	             //i<=burjK.length-1
	 for(int i=0; i<burjK.length; i++ ) 
	 {
		 System.out.println(i+" = "+burjK[i]);
	 }	  
}
}
