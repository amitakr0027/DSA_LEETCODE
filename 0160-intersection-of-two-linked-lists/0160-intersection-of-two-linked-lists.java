/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        Map<ListNode,ListNode> map = new HashMap<>();
        ListNode intersectVal=null;

        while(headA!=null ){
            map.put(headA,headA);
            headA=headA.next;
        }
        while(headB!=null ){
            if(map.containsKey(headB)){
                return headB;
            }
            
            headB=headB.next;
        }
        return null;
        
    }
}