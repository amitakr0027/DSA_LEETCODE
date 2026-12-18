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
    public ListNode rotateRight(ListNode head, int k) {
         if (head == null || head.next == null || k == 0) {
            return head;
        }
 
        int length = 0;
        ListNode temp = head;
        while (temp != null) {
            length++;
            temp = temp.next;
        }
        k = k % length;
        while (k > 0) {
            ListNode secondLast = null;
            ListNode last = head;

            while (last.next != null) {
                secondLast = last;
                last = last.next;
            }
            secondLast.next = null;
            last.next = head;
            head = last;
            k--;
        }
 
        return head;
        
    }
}