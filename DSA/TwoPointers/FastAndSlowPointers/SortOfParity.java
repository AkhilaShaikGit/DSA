package FastAndSlowPointers;

import java.util.Arrays;

public class SortOfParity {
	
	public static int[] sortEven(int[] a) {
		int slow=0;
		int fast =0;
		while (fast<a.length) {
			if(a[fast] %2 ==0) {
				if(a[slow] %2 !=0) {
					int temp = a[fast];
					a[fast]=a[slow];
					a[slow]=temp;
				}
				slow++;
				
			}
			fast++;
		}
		return a;
	}
	
	public static void main(String[] args) {
		int[] a = {2,3,4,8,6,10,1};
		System.out.println(Arrays.toString(sortEven(a)));
	}

}
