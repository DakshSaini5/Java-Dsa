
class Solution {
    public String simplifyPath(String path) {

        Deque<String> st = new ArrayDeque<>();

        String[] paths = path.split("/");

        for (String str : paths) {

            if (str.isEmpty() || str.equals(".")) {
                continue;
            }

            else if (str.equals("..")) {
                if (!st.isEmpty()) {
                    st.removeLast();
                }
            }

            else {
                st.addLast(str);
            }
        }

        StringBuilder result = new StringBuilder();

        for (String dir : st) {
            result.append("/");
            result.append(dir);
        }

        return result.length() == 0 ? "/" : result.toString();
    }
}
