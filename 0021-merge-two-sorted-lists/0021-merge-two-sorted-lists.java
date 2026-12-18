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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ArrayList<Integer> list=new ArrayList<>();
        ListNode current = list1;
        while(current!=null){
            list.add(current.val);
            current=current.next;
        }
        current=list2;
        while(current!=null){
            list.add(current.val);
            current=current.next;

        }
        Collections.sort(list);
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
       
        for (int value : list) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return dummy.next;
        
    }
}