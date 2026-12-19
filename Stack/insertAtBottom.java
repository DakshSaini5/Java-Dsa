import java.util.*;

public class insertAtBottom {

    public static void insertAtBtm(Deque<Integer> st, int element){
        Deque <Integer> st1 = new ArrayDeque<>();

        while(!st.isEmpty()){
        st1.push(st.pop()); 
        }
        
        st.push(element);
        
        while(!st1.isEmpty()){
            st.push(st1.pop());
        }
    }

    
    public static void main(String[] args){

     Deque <Integer> st = new ArrayDeque<>();

     st.push(12);
     st.push(13);
     st.push(14);
     st.push(15);
     st.push(16);
     System.out.println(st);

     insertAtBtm(st, 60);
     System.out.println(st);
    }
}
