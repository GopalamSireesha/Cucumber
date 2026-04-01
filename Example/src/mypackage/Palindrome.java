package mypackage;

public class Palindrome {

	public static void main(String[] args) {
		int n = 124, temp = n, rev = 0;
		
		while(n != 0) {
			rev = rev*10 + n % 10;
			n /= 10;
		}
		System.out.println(temp == rev ? "palindrome": "not palindrome");

	}

}
