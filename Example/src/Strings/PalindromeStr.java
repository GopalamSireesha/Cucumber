package Strings;

public class PalindromeStr {

	public static void main(String[] args) {
		String s = "racecar";
		boolean ispalindrome = true;
		for(int i=0; i<s.length()/2;i++) {
			if(s.charAt(i)!=s.charAt(s.length()-1-i)) {
				ispalindrome = false;
			}
		}
		if(ispalindrome==true) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("not a palindrome");
		}
	}

}
