package Top20InterviewPrograms;

public class Amstrong {

	public static void main(String[] args) {
		int num = 153;
		int sum=0;
		int originalnum = num;
		
		int digits = String.valueOf(num).length();
		
		while(num>0) {
			int digit = num%10;
			sum+=Math.pow(digit, digits);
			num=num/10;
		}
		if(sum==originalnum) {
			System.out.println("Amstrong");
		}else {
			System.out.println("Nil_Amstrong");
		}

	}

}
