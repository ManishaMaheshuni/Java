package box12;

public class Somebody {
	
	public static int binarySearch(int[] arr , int key) {
		int start = 0;
		int end = arr.length-1;
		
		while(start <= end)
		{
		    int mid = (start+end)/2;
		    if(arr[mid] == key)
		    {
		    	return mid;
		    }
		    else if(arr[mid] < key)
		    {
		    	start = mid+1;
		    }
		    else if(arr[mid]>key) {
		    	end = mid-1;
		    }
		}
		return -1;
	}
	
	
  public static void main(String[] args) {
	System.out.println("Main start");
	
   int[] arr = {5,15,22,36,47,59,64,72,81,97};	
   int key = 15;
   
   int res = binarySearch(arr, key);
   
   if(res != -1) {
		 System.out.println(key+" is Present in Index "+res);  
	   }else {
		   System.out.println(key+" Doesn't Exist");
	   }

	System.out.println("Main End");
}
}
