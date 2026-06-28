package InwardPointers;

import java.util.Arrays;

public class ReverseArray {
	
	public static int[] reverseArray(int[] arr) {
		if(arr.length ==0) {
			return new int[] {};
		}
		int left =0;
		int right =arr.length-1;
	
		while(left<right) {
			
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			left++;
			right--;
		}
		
		return arr;
	}
	
	public static void main(String[] args) {
		int[] arr = {9,0,8,7,5,4,3,2,1};
		int[] result = reverseArray(arr);
		System.out.println(Arrays.toString(result));
	}

}
