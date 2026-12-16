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
        ListNode curr = head;
        int size = 0;
        while(curr != null){
            size++;
            curr = curr.next;
        }
        int number = size/k;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        curr = head;
        int last = number*k;
        for(int i = 0; i < number; i++){
            ListNode groupStart = curr;
            ListNode beforeGroup = prev;

            ListNode next = null;

            for(int j = 0; j < k; j++){
                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            beforeGroup.next = prev;
            groupStart.next = curr;

            prev = groupStart;
        }

        return dummy.next;
    }
}