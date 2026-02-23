package Top20InterviewPrograms;

public class MissingNumbers {

	public static void main(String[] args) {
		int a[]= {2,3,5,6};
		int Sum=0;
		int Sum1=0;
		
		for(int i=0; i<=a.length-1; i++) {
			Sum+=a[i];
		}

for(int j=2; j<=6;j++) {
	Sum1+=j;
	
}

System.out.println(Sum1-Sum);
	}

}
