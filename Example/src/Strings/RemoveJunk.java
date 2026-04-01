package Strings;

public class RemoveJunk {

	public static void main(String[] args) {
		String s = "welcome";
		String siri = "";
		for(int i=0; i<s.length(); i++) {
			char c = s.charAt(i);
			if((c >= 'A' && c <= 'Z')|| (c >= 'a' && c <= 'z')){
				siri += c;
			}
		}
		System.out.println(siri);
	}

}
