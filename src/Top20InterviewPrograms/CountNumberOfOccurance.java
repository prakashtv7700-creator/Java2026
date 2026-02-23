package Top20InterviewPrograms;

public class CountNumberOfOccurance {

	public static void main(String[] args) {
		String S = "java is my love";
		
		int StringLength= S.length();
		
	    int afterremoving	=S.replaceAll("j", "").length();
	    
	    System.out.println("number of occureance of j is :" + (StringLength-afterremoving));

	}

}
