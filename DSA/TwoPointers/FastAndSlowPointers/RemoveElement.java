package FastAndSlowPointers;

import java.util.Arrays;

public class RemoveElement {
	
	public static int remove(int[] a, int target) {
		if(a.length == 0) {
			return 0;
		}
		int slow =0;
		int fast =0;
		while(fast < a.length) {
			if(a[fast] != target) {
				if(a[slow] == target) {
					int temp = a[fast];
					a[fast]=a[slow];
					a[slow] = temp;
				}
				slow++;
			}
			fast++;
		}
		return slow;
	}
	
	public static void main(String[] args) {
		int[] a = {3,4,2,1,3};
		System.out.println(remove(a,3));
	}

}
