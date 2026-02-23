package Top20InterviewPrograms;

import java.util.HashSet;
import java.util.Set;

public class PrintOnlytheDuplicate {

	public static void main(String[] args) {
	      String S[]= {"Selenium", "java", "testNG", "java", "Selenium"};
          Set<String> Set = new HashSet<String>();
          
          for(String Str:S) {
        	  if(!Set.add(Str)) {
        		  System.out.println(Str);
        	  }
          }
	}

}
