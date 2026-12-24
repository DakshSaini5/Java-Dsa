class Solution {
    public String removeDuplicates(String s) {
        Deque<Character> st = new ArrayDeque<>();

        if(s.isEmpty()) return "";
        for (char ch : s.toCharArray()) {
            if (!st.isEmpty() && ch == st.peek()) {
                st.pop();
            } else {
                st.push(ch);
            }
        }
        StringBuilder result = new StringBuilder();

        while (!st.isEmpty()) {
            result.append(st.removeLast());
        }

        return result.toString();
    }
}