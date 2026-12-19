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
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head != null && k < 1)
            return head;
        ListNode temp = head;
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        int length = 0;
        int totalrev = 0;

        while (temp != null) {
            length++;
            temp = temp.next;
        }
        temp = head;
        while (temp != null) {
            Stack<ListNode> st = new Stack<>();
            int count = 0;
             if (length - totalrev < k) {
                tail.next = temp;
                break;
            }


            while (temp != null && count < k) {

                st.push(temp);
                temp = temp.next;
                count++;
                totalrev++;

            }
            while (!st.isEmpty()) {
                tail.next = st.peek();
                st.pop();
                tail = tail.next;
            }
                  tail.next = temp;
        }

     
        return dummy.next;

    }

}