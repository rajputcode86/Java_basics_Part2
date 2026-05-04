package program;

public class Reverse_num {

	public static void main(String[] args) {
		
		// reversing using while loop
		
		int num = 123;
		int rev = 0;
		
		while(num > 0) 
		{
			int digit = num % 10; // get the last number i.e. 3, then 2, 
			rev = rev*10+digit; // 0*10+3=3, 3*10+2=32, 32*10+1=321
			num = num / 10; // remove last digit i.e. 3, then 2  then 1
			
		}

		System.out.println(rev);
		
		// reversing using for loop
		
		for (int i = num ; i < num; i++)
			
		{
			int digit = num % 10;
			rev = rev * 10 + digit;
			
		}
		
		System.out.println(rev);
		
	}

}
