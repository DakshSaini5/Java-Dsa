import java.util.ArrayDeque;
import java.util.Deque;

public class insertElementinSortedStack {

    public static void InsertAtPosValue(Deque<Integer> st, int x) {

        if (st.isEmpty() || st.peek() <= x) {
            st.push(x);
            return;
        }

        int top = st.pop();

        InsertAtPosValue(st, x);

        st.push(top);
    }

    public static void main(String[] args) {
        Deque<Integer> st = new ArrayDeque<>();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);

        System.out.println(st);

        InsertAtPosValue(st, 25);

        System.out.println(st);
    }
}