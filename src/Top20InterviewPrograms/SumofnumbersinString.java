package Top20InterviewPrograms;

public class SumofnumbersinString {

	public static void main(String[] args) {
		String S = "a7b1c5";
		int sum = 0;
		
		for(char ch : S.toCharArray()) {
			if(Character.isDigit(ch)) {
				sum = sum + ch - '0';// converts char to number subtract with char ='0' //ASCII of 0=48,1=49..
			}
			}
		
System.out.println(sum);
	}

}
