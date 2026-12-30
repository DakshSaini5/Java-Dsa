class Solution {
    public String removeKdigits(String num, int k) {

        Deque<Character> st = new ArrayDeque<>();

        for(int i = 0; i < num.length(); i++) {

            char ch = num.charAt(i);

            while(!st.isEmpty() && k > 0 && st.peek() > ch) {
                st.pop();
                k--;
            }

            st.push(ch);
        }

        while(k > 0) {
            st.pop();
            k--;
        }

        StringBuilder ans = new StringBuilder();

        while(!st.isEmpty()) {
            ans.append(st.removeLast());
        }

        while(ans.length() > 1 && ans.charAt(0) == '0') {
            ans.deleteCharAt(0);
        }

        return ans.length() == 0 ? "0" : ans.toString();
    }
}