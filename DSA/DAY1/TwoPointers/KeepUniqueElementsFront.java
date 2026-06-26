package TwoPointers;

import java.util.Arrays;

public class KeepUniqueElementsFront {
	
	public static int[] removeDuplicates(int[] arr) {
		int left =0;
		int right = 1;
		while(right < arr.length) {
			if(arr[left] != arr[right]) {
				left++;
				arr[left] = arr[right];
				
			}
			right++;
		}
		return arr;
	}
	public static void main(String[] args) {
		int[] arr = {1,2,2,3,4,4,5,6};
		System.out.println(Arrays.toString(removeDuplicates(arr)));
		
	}

}
