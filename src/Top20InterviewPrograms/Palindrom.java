package Top20InterviewPrograms;

public class Palindrom {

	public static void main(String[] args) {
		String S ="madam";
		String Rev ="";
		for(int i=S.length()-1; i>=0;i--) {
			Rev+=S;
			if(Rev.equals(S)) {
				System.out.println(S+" is a palindrome");
			}
		}

	}

}
