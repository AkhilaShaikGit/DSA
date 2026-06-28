package FastAndSlowPointers;

import java.util.Arrays;

public class MoveAllZeroesToTheEnd {
	
	public static int[] move(int[] arr) {
		if(arr.length ==0) {
			return new int[] {};
		}
		int slow=0;
		int fast=1;
		while(fast < arr.length) {
			if(arr[fast] !=0 ) {
				if(arr[slow] ==0) {
				int temp = arr[slow];
				arr[slow] = arr[fast];
				arr[fast] = temp;
				}
				slow++;
			}
			fast++;
		}
		return arr;
	}
	
	public static void main(String[] args) {
		int[] arr = {0,0,1,1,3,4};
		System.out.println(Arrays.toString(move(arr)));
		
		int[] a = {1,3,4};
		System.out.println(Arrays.toString(move(a)));
		
		
	}

}
