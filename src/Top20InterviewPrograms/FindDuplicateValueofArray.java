package Top20InterviewPrograms;

import java.util.HashMap;
import java.util.Map;

public class FindDuplicateValueofArray {

		    public static void main(String[] args) {
		    	String[] S= {"a","b","c","b","a"};
		    Map< String, Integer> mymap = new HashMap<String, Integer>();
		    
		    for(String Str: S) {
		    	if(mymap.containsKey(Str)) {
		    		mymap.put(Str, mymap.get(Str)+1);
		    	}else {
		    		mymap.put(Str, 1);
		    	}
		    	
		    }System.out.println(mymap);
		    	
		    for(String key:mymap.keySet()) {
		    	if(mymap.get(key)>1) {
		    		System.out.println(key+"="+mymap.get(key));
		    	}
		    }
		    	
		    	
		    	
}
}