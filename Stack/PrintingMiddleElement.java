import java.util.*;

public class PrintingMiddleElement {

    public static void MiddleElement(Deque<Integer> st, int count, int size) {
        if (count == size / 2) {
            int middleElement = st.peek();
            System.out.println("Middle element : " + middleElement);
            return;
        }

        st.pop();
        count++;
        MiddleElement(st, count, size);
    }
    public static void main(String[] args) {
        Deque<Integer> st = new ArrayDeque<>();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(32);
        st.push(38);

        int count = 0;
        int size = st.size();

        System.out.println("Stack top element : "+ st.peek());

        MiddleElement(st, count, size);

    }
}
