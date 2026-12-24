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
    public boolean hasCycle(ListNode head) {
        Set<ListNode> set = new HashSet<>();
        return !find(head, set);
    }

    public boolean find(ListNode head, Set<ListNode> set){
        if(head == null){
            return true;
        }

        if(set.contains(head)){
            return false;
        }

        
        set.add(head);

        return find(head.next, set);
    }
}
