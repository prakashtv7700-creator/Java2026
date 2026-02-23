package Top20InterviewPrograms;

import java.util.Arrays;

public class ReverseThewords {

	public static void main(String[] args) {
		String S = "This is My Time";
		String rev = "";
	    String[] words = S.split(" ");
	    
	   System.out.println(Arrays.toString(words));
	    for(int i=words.length-1; i>=0; i--) {
	    	rev = rev+words[i]+" ";
	    	
	    }
	    
	    System.out.println(rev);
	}

}
