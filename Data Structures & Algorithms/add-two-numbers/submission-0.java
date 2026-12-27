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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        //105
        // 13
        //--
        //118
        ListNode dummy = new ListNode();
        ListNode head = dummy;

        int multi = 1;
        int carry = 0;

        while(l1 != null || l2 != null){
            int val1 = (l1 != null) ? l1.val : 0;
            int val2 = (l2 != null) ? l2.val : 0;

            int value = val1 + val2 + carry;
            carry = (value >= 10) ?  1 : 0;
            value = (value >= 10) ? value - 10 : value;
            
            head.next = new ListNode(value);
            head = head.next;

            multi *= 10;
            if(l1 != null){
                l1 = l1.next;
            }
            if(l2 != null){
                l2 = l2.next;
            }
            
        }

        if(carry == 1){
            head.next = new ListNode(1);
        }

        return dummy.next;
    }
}
