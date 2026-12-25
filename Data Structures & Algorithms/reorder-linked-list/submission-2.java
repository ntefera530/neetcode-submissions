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
    public void reorderList(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        while(fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode prev = null;
        ListNode front = slow.next;
        slow.next = null;

        while(front != null){
            ListNode buffer = front.next;
            front.next = prev;
            prev = front;
            front = buffer;
        }
        ListNode dummy = new ListNode();
        boolean flag = true;

        while(head != null & prev != null){
            if(flag){
                dummy.next = head;
                dummy = dummy.next;
                head = head.next;
                flag = !flag;
            }
            else{
                dummy.next = prev;
                dummy = dummy.next;
                prev = prev.next;
                flag = !flag;
            }
        }
        if(head != null){
            dummy.next = head;
        }
        else if(prev != null){
            dummy.next = prev;
        }

    }
}
