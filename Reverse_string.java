package program;

public class Reverse_string {

	public static void main(String[] args) 
	{
		// should print java in reverse for example avaj
		
		String name = "java";
		String rev = "";
		
		for (int i = name.length()-1; i >= 0; i--)
		{
			rev = rev + name.charAt(i);
		}
		
		System.out.println(rev);
		if (name.equals(rev))
		{
			System.out.println("Palindrome");
		}

		else 
		{
			System.out.println("Not palindrome");
		}
		
		
		
		
		String num = "101";
		String reverse = "";
		
		for (int i = num.length()-1; i >= 0; i--)
		{
			reverse = reverse + num.charAt(i);
		}
		
		System.out.println(reverse);
		if (num.equals(reverse))
		{
			System.out.println("Palindrome");
		}

		else 
		{
			System.out.println("Not palindrome");
		}
		
		
		
	}

}
