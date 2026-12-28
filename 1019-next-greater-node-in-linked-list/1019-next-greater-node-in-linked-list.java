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

        ListNode temp = head;
        int n = 0;

        while(temp != null){
            n++;
            temp = temp.next;
        }

        int [] answer = new int[n];
        temp = head;
        int i = 0;

        while(temp !=null){
            ListNode current = temp.next;

            while(current != null){
                if(temp.val < current.val){
                    answer[i] = current.val;
                    break;
                }
                current = current.next;
            }
            temp = temp.next;
            i++;
        }
        return answer;
    }
}