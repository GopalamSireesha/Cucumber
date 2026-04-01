package Strings;

import java.util.Arrays;

public class ReverseString {

	public static void main(String[] args) {
		String s = "welcome";
		String rev = " ";
//		for(int i=s.length()-1; i>=0; i--) {
//			rev += s.charAt(i);
//		}
//		System.out.println(rev);
		char a[] = s.toCharArray();
		for(int i=a.length-1; i>=0; i--) {
			rev += a[i];
		}
	System.out.println(rev);
	}

}
