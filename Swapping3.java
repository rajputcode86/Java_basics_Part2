package program;

public class Swapping3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int a = 20;
		int b = 30;
		
		System.out.println("Before swapping a = " + a + " " + "and b = " + b);
		// we want a should be 30 and b should be 20 without any 3rd variable
		
		a = a + b; // a becomes 50
		b = a - b; // b becomes 20, i.e. 50 - 30
		
		a = a - b; // a becomes 20 i.e. 50 - 30		
		
		System.out.println("Before swapping a = " + a + " " + "and b = " + b);
		
	}

}
