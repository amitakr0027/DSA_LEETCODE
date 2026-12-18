/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }

        HashMap<Node, Node> nodeMap = new HashMap<>();
        Node current = head;

        // Create one cloned node for every original node.
        // The map stores each original node with its corresponding clone
        // so that the next and random pointers can be connected later.
        while (current != null) {
            nodeMap.put(current, new Node(current.val));
            current = current.next;
        }

        current = head;

        // Connect the next and random pointers of every cloned node.
        // Each original pointer is replaced with the corresponding
        // cloned node using the mapping created above.
        while (current != null) {
            nodeMap.get(current).next = nodeMap.get(current.next);
            nodeMap.get(current).random = nodeMap.get(current.random);

            current = current.next;
        }
        return nodeMap.get(head);
        
    }
}