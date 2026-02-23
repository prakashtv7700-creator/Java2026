package Top20InterviewPrograms;

import java.util.Arrays;

public class CountNumberofWords {

	public static void main(String[] args) {
		String S ="count the number of words";
		String S1[]= S.trim().split("\\s+");
		
	int numberofwords = S1.length;
	
		System.out.println(numberofwords);
		//System.out.println(Arrays.toString(S1));

	}

}
