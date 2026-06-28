package InwardPointers;

public class Palindrome {
	
	public static boolean isPalindrome(String word) {
		if(word.isEmpty() || word == null) {
			return false;
		}
		int left =0;
		int right =word.length()-1;
		
		while(left < right) {
			if(word.charAt(left ) != word.charAt(right)) {
				return false;
			}else {
				left++;
				right--;
			}
		}
		return true;
	}
	
	public static void main(String[] args) {
		String sample1 ="madam";
		String sample2 ="Aunty";
		System.out.println("Is "+sample1+" a palindrome ? "+isPalindrome(sample1));
		System.out.println("Is "+sample2+" a palindrome ? "+isPalindrome(sample2));
	}

}
