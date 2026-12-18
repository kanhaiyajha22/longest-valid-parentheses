import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class LongestValidParentheses {
    // Input contains only '(' and ')'. Time O(n), extra space O(n).
    public static int longestValidParentheses(String s) {
        int[] stack = new int[s.length() + 1];
        int top = 0;
        stack[0] = -1; // Boundary before the first possible valid substring.
        int longest = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack[++top] = i;
            } else if (top == 0) {
                // No matching opening bracket. Start fresh after this index.
                stack[0] = i;
            } else {
                top--;
                // The remaining top is just before the valid suffix.
                longest = Math.max(longest, i - stack[top]);
            }
        }
        return longest;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        String s = input.readLine();
        System.out.println(longestValidParentheses(s == null ? "" : s));
    }
}
