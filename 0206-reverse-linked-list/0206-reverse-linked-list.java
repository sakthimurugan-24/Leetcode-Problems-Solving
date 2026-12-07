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
    public ListNode reverseList(ListNode head) {
        ListNode cur=head;
        ListNode p=null;
        ListNode t=null;
        while(cur!= null){
            p = cur;
            cur=cur.next;
            p.next=t;
            t=p;
        }
        return t;
    }
}