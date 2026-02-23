package Top20InterviewPrograms;

public class SwapTwoNumbers {

	public static void main(String[] args) {
		int x= 5;
		int y= 10;
		
		/*// Add and Subtraction
		
		x = x+y;// x=15
		y = x-y;// y=5
		x = x-y;// x=10
		
		System.out.println(x);
		System.out.println(y);
*/
		
		/*	// Multiplication  and division
		
		x= x*y; // 50
		y = x/y; // 5
		x = x/y; // 10
		System.out.println(x);
		System.out.println(y);
		
		*/
		
		// xor
		
		x= x ^ y; 
		y = x ^ y;
		x = x ^ y;
		System.out.println(x);
		System.out.println(y);
		
	}

}
