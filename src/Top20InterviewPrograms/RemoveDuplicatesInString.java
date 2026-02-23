package Top20InterviewPrograms;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesInString {
	
	public static void main(String[] args) {
		String S = "Billlaaaa";
		StringBuilder result = new StringBuilder();
		
		Set<Character> Myset = new HashSet<Character>();
		for(char ch : S.toCharArray()) {
			if(!Myset.contains(ch)) {
				Myset.add(ch);
				result.append(ch);
			}
			
		}
		
	System.out.println(result);
	}
}
