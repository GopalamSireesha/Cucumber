package practiceQA;
import java.util.*;
 
public class LastLetterShuffle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string");
        String[] sentence = sc.nextLine().split(" ");
        // StringBuilder to collect the final sentence
        StringBuilder result = new StringBuilder();
        for (String words : sentence) {
            char[] array = words.toCharArray();
            // Swap first and last characters
            char temp = array[0];
            array[0] = array[array.length - 1];
            array[array.length - 1] = temp;
            // Convert back to string
            String newWord = new String(array);
            // Append to result with a space
            result.append(newWord).append(" ");
        }
        // Trim trailing space and print
        System.out.println("Modified sentence: " + result.toString().trim());
    }
}