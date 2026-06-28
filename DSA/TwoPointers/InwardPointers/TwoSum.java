package InwardPointers;

import java.util.Arrays;

public class TwoSum {
	
	public static int[] twoSum( int[] arr, int target) {
		int left =0;
		int right=arr.length-1;
		
		while(left<right) {
			if(arr[left]+arr[right] >target) {
				right--;
			}else if(arr[left]+arr[right]<target) {
				left++;
			}else {
				return new int[] {left,right};
			}
		}
		return new int[] {} ;
	}
	
	public static void main(String[] main) {
		int[] arr = {1,2,3,4,5,6,7};
		int[] result = twoSum(arr,10);
		System.out.println(Arrays.toString(result));
	}

}
