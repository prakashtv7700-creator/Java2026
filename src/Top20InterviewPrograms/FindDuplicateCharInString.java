package Top20InterviewPrograms;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FindDuplicateCharInString {

	public static void main(String[] args) {
		String S = "Programmingg";
	  Map<Character, Integer> mymap = new HashMap<Character, Integer>();
	    
	    for(char ch :S.toCharArray()) {
	    	if(mymap.containsKey(ch)) {
	    		mymap.put(ch, mymap.get(ch)+1);
	    	}else {
	    		mymap.put(ch,1);
	    	}
	    }
		System.out.println(mymap);
		
		
		
		for(char key :mymap.keySet()) {
			if(mymap.get(key)>1) {
				System.out.println(key +"="+ mymap.get(key));
			}
		}
		
		  /*	Set<Character> Set = new HashSet<>();
		Set<Character> DupSet = new HashSet<>();
		for(char ch :S.toCharArray()) {
			if(!Set.add(ch)) {
		        DupSet.add(ch);
			}
		}
		System.out.println(DupSet);*/
	}
	
}
