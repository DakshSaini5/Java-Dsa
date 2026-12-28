/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[] nextLargerNodes(ListNode head) {

        List<Integer> values = new ArrayList<>();

        // Step 1: Store linked list values in an ArrayList
        while (head != null) {
            values.add(head.val);
            head = head.next;
        }

        int n = values.size();

        // Step 2: Create answer array
        int[] answer = new int[n];

        Deque<Integer> st = new ArrayDeque<>();
        
        for(int i = 0; i < n; i++){
            
            while(!st.isEmpty() && values.get(i) > values.get(st.peek())) {
                int index= st.pop();
                answer[index] = values.get(i);
            }
            st.push(i);
        }
        return answer;

    }
}

//         ListNode temp = head;
//         int n = 0;

//         while(temp != null){
//             n++;
//             temp = temp.next;
//         }

//         int [] answer = new int[n];
//         temp = head;
//         int i = 0;

//         while(temp !=null){
//             ListNode current = temp.next;

//             while(current != null){
//                 if(temp.val < current.val){
//                     answer[i] = current.val;
//                     break;
//                 }
//                 current = current.next;
//             }
//             temp = temp.next;
//             i++;
//         }
//         return answer;
//     }
// }