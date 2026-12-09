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
    public ListNode swapPairs(ListNode head) {
         if (head==null || head.next==null){
            return head;
        }
        ListNode newNode=head.next;
        ListNode currNode=head;
        ListNode prev=null;
        while (currNode!=null && currNode.next !=null){
            ListNode first=currNode;
            ListNode second=currNode.next;
            ListNode third=second.next;
            second.next=first;
            first.next=third;
            if (prev!=null){
                prev.next=second;
            }
            prev=first;
            currNode=third;
        }
        return newNode;
    }
}