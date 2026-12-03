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
    public ListNode removeNthFromEnd(ListNode head, int i) {
        int n=1;
        ListNode first=head;
        ListNode prev=null;
        while (first!=null){
            ListNode temp=first.next;
            first.next=prev;
            prev=first;
            first=temp;
        }
        if (i==1){
            prev=prev.next;
        }else{
            ListNode dupFirst=prev;
            while (dupFirst!=null){
                if (n+1==i){
                    dupFirst.next=dupFirst.next.next;
                    break;
                }
                dupFirst=dupFirst.next;
                n++;
            }
        }
        first=prev;
        head=null;
        while (first!=null){
            ListNode temp=first.next;
            first.next=head;
            head=first;
            first=temp;
        }
        return head;
    }
}