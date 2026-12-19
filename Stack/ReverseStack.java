import java.util.*;

class Solution {

    public static void reverseStack(Stack<Integer> st) {

        // Base case
        if (st.empty()) {
            return;
        }

        // Store and remove top element
        int topValue = st.peek();
        st.pop();

        // Recursive call
        reverseStack(st);

        // Insert removed element at bottom
        insertAtBottom(st, topValue);
    }

    public static void insertAtBottom(Stack<Integer> st, int element) {

        // Base case
        if (st.empty()) {
            st.push(element);
            return;
        }

        // Remove top element
        int top = st.pop();

        // Recursive call
        insertAtBottom(st, element);

        // Restore element
        st.push(top);
    }

    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);

        reverseStack(st);

        System.out.println(st);
    }
}
