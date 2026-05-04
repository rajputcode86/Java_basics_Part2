package program;

public class Swapping2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		// x = 10, y = 20, z = 30
		// x = 30, y = 10, z = 20
		
		int x = 10;
		int y = 20;
		int z = 30;
		int temp;
		
		System.out.println("Before swapping x = " + x + " " + "y = " + y + " "+ "z =" + " "+ z);
		
		temp = x; // temp is 10 and x is empty
		x = z; // x is 30 and z is empty
		z = y; // z is 20 and y is empty
		y = temp; // y is 10 and temp is empty
		
		
		System.out.println("After swapping x = " + x + " " + "y = " + y + " "+ "z =" + " "+ z);
		
				
				
	}

}
