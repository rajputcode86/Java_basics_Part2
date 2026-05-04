package program;

public class factorial {

	public static void main(String[] args) {
		
		// factorial of 3, i.e. 3*2*1 = 6
		
		int num = 6;
		int fact = 1;
		
		for (int i=1; i<=num; i++)
		{
			fact= fact*i;
		}
		
		System.out.println(fact);
		

	}

}
