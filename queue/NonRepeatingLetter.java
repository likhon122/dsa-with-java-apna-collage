package queue;

import java.util.LinkedList;
import java.util.Queue;

public class NonRepeatingLetter {

    public static void nonRepeatingLetter(String str){
        // Check if string is not empty
        if (str == null || str.isEmpty()) {
            return;
        }
        int[] freq = new int[26]; // a to z
        Queue<Character> queue = new LinkedList<>();
        for (int i = 0; i < str.length(); i ++){
            char ch = str.charAt(i);
            // Check character is valid
            if (ch < 'a' || ch > 'z') {
                continue;
            }

            queue.add(ch);
            freq[ch - 'a']++;

            while (!queue.isEmpty() && freq[queue.peek() - 'a'] > 1){
                queue.remove();
            }
            // Print first non-repeating letter
            System.out.print(queue.isEmpty() ? -1 : queue.peek());
        }
    }

    static void main(String[] args) {
        String str = "aabccxb";
        nonRepeatingLetter(str);

    }
}
