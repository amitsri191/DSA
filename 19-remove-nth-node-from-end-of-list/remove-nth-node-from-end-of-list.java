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
        int length=1,n=1;
        if (head==null){
            return null;
        }
        ListNode first=head;
        while(first.next!=null){
           first=first.next;
           length++;
        }
        int remove=(length+1)-i;
        if (remove==1){
            head=head.next;
        }else{
            ListNode du=head;
            while (du!=null){
                if (n+1==remove){
                    du.next=du.next.next;
                    break;
                }
                du=du.next;
                n++;
            }
        }
        return head;
    }
}