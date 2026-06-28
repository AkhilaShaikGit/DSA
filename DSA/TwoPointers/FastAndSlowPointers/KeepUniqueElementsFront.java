package FastAndSlowPointers;


import java.util.Arrays;

public class KeepUniqueElementsFront {
	
	public static int[] removeDuplicates(int[] arr) {
		int slow =0;
		int fast = 1;
		while(fast < arr.length) {
			if(arr[fast] != arr[slow]) {
				slow++;
				arr[slow] = arr[fast];
			}
			fast++;
		}
		return arr;
	}
	public static void main(String[] args) {
		int[] arr = {1,2,2,3,4,4,5,6};
		System.out.println(Arrays.toString(removeDuplicates(arr)));
		
	}

}
