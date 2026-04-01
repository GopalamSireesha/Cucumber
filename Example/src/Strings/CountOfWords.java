package Strings;

public class CountOfWords {

	public static void main(String[] args) {
		String s = "welcome to java programming";
		String a[]=s.trim().split("\\s+");
		
			System.out.println(a.length);

	}

}
