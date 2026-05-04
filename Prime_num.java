package program;

public class Prime_num {

	public static void main(String[] args) {
		
		int num = 11;
		int count = 0;
		
		for (int i=1; i<=num; i++)
		{
			if (num%i==0)
			{
				count++;
			}

		}
		
		if (count==0)
		{
			System.out.println("prime no");
		}
		
		else 
		{
			System.out.println("No prime no");
		}


	}

}
