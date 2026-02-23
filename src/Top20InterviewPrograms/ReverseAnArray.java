package Top20InterviewPrograms;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ReverseAnArray {

	public static void main(String[] args) {
		String [] arr = {"Hi", "How", "Are", "You" };
		/*
		String Rev = "";
		
		for(int i=arr.length-1; i>=0;i--) {
			Rev += arr[i]+ " ";
			
		}
		//System.out.println(Rev);
		
		String [] Revarr= Rev.split(" ");
		System.out.println(Arrays.toString(Revarr));
*/
		
	int start=0;
	int end = arr.length-1;
	
	
	while(start<end) {
		String temp = arr[start];
		arr[start] = arr[end];
		arr[end]= temp;
		start++;
		end--;
		
	}
		//for(String str:arr) {
			System.out.print(Arrays.toString(arr));
		//}
	}

}
