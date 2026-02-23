package Top20InterviewPrograms;

public class FindSecondLargestInArray {

	public static void main(String[] args) {
		int arr[]= {20,45,72,13,9,34};
		int Largest=Integer.MIN_VALUE;
		int SecondLargest=Integer.MIN_VALUE;
		
		for(int num :arr) {
			if(num>Largest) {
				SecondLargest = Largest;
				Largest = num;
				
				
			}else if(num>SecondLargest && num != Largest){
				SecondLargest = num;
			}
		}
 System.out.println(Largest +" "+ SecondLargest);
	}

}

