package Top20InterviewPrograms;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FindDpulicateoccurancewithList {

	public static void main(String[] args) {
		   List<Integer> list = Arrays.asList(1, 2, 3, 2, 4, 1, 5, 2);
		   
		   Map<Integer, Integer> mymap = new HashMap<Integer, Integer>();
		   for(int L : list) {
			   if(mymap.containsKey(L)) {
				   mymap.put(L, mymap.get(L)+1);
			   }else{
				   mymap.put(L,1);
			   }
		   }
System.out.println(mymap);

           for(Integer Key:mymap.keySet()) {
        	   if(mymap.get(Key)>1) {
        		   System.out.println(Key+"="+mymap.get(Key));
        	   }
           }

	}

}
