package Practice;

public class Frequency {
	
	    public static void main(String[] args) {
	        String input = "letsleuuuuuooooyyyyyyfffvfvvvarnjava";
	        int[] freq = new int[256];

	        for (char c : input.toCharArray()) {
	            //if (c < 256) 
	            {
	                freq[c]++;
	            }
	        }

	        for (int i = 0; i < 256; i++) {
	            if (freq[i] > 0) {
	                System.out.println((char) i + " = " + freq[i]);
	            }
	        }
	    }
	}


