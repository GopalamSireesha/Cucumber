package practiceQA;
import java.util.*;
public class LetterMagic {
	    public static void main(String[] args) {
	 
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the sentence");
	        String sentence = sc.nextLine();
	 
	        // Check numbers
	        if (hasNumber(sentence)) {
	            System.out.println(sentence + " is an invalid sentence with numbers");
	            return;
	        }
	 
	        // Check special characters
	        if (hasSpecial(sentence)) {
	            System.out.println(sentence + " is an invalid sentence with special characters");
	            return;
	        }
	 
	        // Split into words
	        String[] words = sentence.trim().split("\\s+");
	 
	        if (words.length % 2 != 0) {
	            System.out.println(sentence + " is an invalid sentence with odd length " + words.length);
	            return;
	        }
	 
	        // Convert all to lower
	        for (int i = 0; i < words.length; i++) {
	            words[i] = words[i].toLowerCase();
	        }
	 
	        // Step 1: merge alternate
	        String w1 = "";
	        String w2 = "";
	        for (int i = 0; i < words.length; i++) {
	            if (i % 2 == 0) w1 += words[i];
	            else w2 += words[i];
	        }
	 
	        // Step 2: remove most frequent letter
	        w1 = removeMostFreq(w1);
	        w2 = removeMostFreq(w2);
	 
	        // Step 3: find smallest & largest letters
	        char min1 = minLetter(w1);
	        char max1 = maxLetter(w1);
	        char min2 = minLetter(w2);
	        char max2 = maxLetter(w2);
	 
	        // Step 4: print repeated pattern
	        String out1 = repeat(min1, w1.length()) + repeat(max1, w1.length());
	        String out2 = repeat(min2, w2.length()) + repeat(max2, w2.length());
	 
	        System.out.println(out1 + " " + out2);
	    }
	    private static boolean hasNumber(String s) {
	        for (char c : s.toCharArray()) {
	            if (Character.isDigit(c)) return true;
	        }
	        return false;
	    }
	 
	    private static boolean hasSpecial(String s) {
	        for (char c : s.toCharArray()) {
	            if (!(Character.isLetter(c) || Character.isWhitespace(c)))
	                return true;
	        }
	        return false;
	    }
	 
	    private static String removeMostFreq(String s) {
	        int[] freq = new int[26];
	        for (char c : s.toCharArray()) freq[c - 'a']++;
	 
	        int max = 0;
	        int letterIndex = -1;
	 
	        for (int i = 0; i < 26; i++) {
	            if (freq[i] > max) {
	                max = freq[i];
	                letterIndex = i;
	            } else if (freq[i] == max && max > 0 && i < letterIndex) {
	                letterIndex = i;
	            }
	        }
	 
	        char remove = (char) (letterIndex + 'a');
	        String result = "";
	 
	        for (char c : s.toCharArray()) {
	            if (c != remove) result += c;
	        }
	 
	        return result;
	    }
	 
	    private static char minLetter(String s) {
	        char m = 'z';
	        for (char c : s.toCharArray()) {
	            if (c < m) m = c;
	        }
	        return m;
	    }
	
	    
	    private static char maxLetter(String s) {
	        char m = 'a';
	        for (char c : s.toCharArray()) {
	            if (c > m) m = c;
	        }
	        return m;
	    }
	 
	    private static String repeat(char c, int n) {
	        String r = "";
	        for (int i = 0; i < n; i++) r += c;
	        return r;
	    }
	}


