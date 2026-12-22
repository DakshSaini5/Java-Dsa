import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int minAddToMakeValid(String s) {
        int openingB = 0; // Unmatched '(' waiting for a matching ')'
        int closingB = 0; // Unmatched ')' that needs a preceding '('

        Deque<Character> st = new ArrayDeque<>();

        if (s.isEmpty()) return 0;

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                openingB++;
            } else if (ch == ')') {
                if (openingB > 0) {
                    openingB--; // Matches an earlier '('
                } else {
                    closingB++; // No '(' to match this ')', so we'll need to add one
                }
            }
        }

        return openingB + closingB;
    }
}