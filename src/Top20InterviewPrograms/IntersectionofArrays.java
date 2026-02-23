package Top20InterviewPrograms;

import java.util.HashSet;
import java.util.Set;

public class IntersectionofArrays {

	public static void main(String[] args) {
		int arr1[] = {1,2,3,4};
		int arr2[] = {3,4,5,6};
		
		Set<Integer> set = new HashSet<Integer>();
		Set<Integer> intersect = new HashSet<Integer>();
		
		for(int num :arr1) {
			set.add(num);
		}
		
		for(int num: arr2) {
			if(set.contains(num)) {
				intersect.add(num);
			}
		}
		
		System.out.println(intersect);
	}

}
