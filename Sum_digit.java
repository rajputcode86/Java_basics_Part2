package program;

import java.util.concurrent.StructuredTaskScope.ShutdownOnSuccess;

import javax.print.attribute.SetOfIntegerSyntax;

public class Sum_digit {

	public static void main(String[] args) {
		
		// Sum using while loop
		int num = 892;
		int sum = 0;
		
		while (num > 1)
		{
			int add = num % 10; // modulus is 2, 9, 8
			
			sum = sum + add; 
			num = num / 10;

		}
		
		System.out.println(sum);
		
		// Sum using for loop

		
			for (int i = num ; i < num; i++)
				
		{
				int add = num % 10; // modulus is 2, 9, 8
				
				sum = sum + add; 

		}
		
		System.out.println(sum);
		
		
		
		
	}

}
