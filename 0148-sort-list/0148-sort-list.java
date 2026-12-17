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
    public ListNode sortList(ListNode head) {
        //special case
        if(head == null || head.next == null){
            return head;
        }
        //find mid 
        ListNode mid = findMid(head);
        //divide and call
        ListNode rightHead = mid.next;
        mid.next = null;
        ListNode newleft = sortList(head);
        ListNode newRight = sortList(rightHead);
        //merge
        return merge(newleft, newRight);
    }
    public ListNode findMid(ListNode head){
        ListNode slow = head;
        ListNode fast = head.next;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public ListNode merge(ListNode newleft, ListNode newRight){
        ListNode mergedLL = new ListNode(-1);
        ListNode temp = mergedLL;
        while(newleft != null && newRight != null){
            if(newleft.val <= newRight.val){
                temp.next = newleft;
                newleft = newleft.next;
                temp = temp.next;
            }else{
                temp.next = newRight;
                newRight = newRight.next;
                temp = temp.next;
        }
        }
        //remaining
        while(newleft != null){
            temp.next = newleft;
            newleft = newleft.next;
            temp = temp.next; 
        }
        
        while(newRight != null){
            temp.next = newRight;
            newRight = newRight.next;
            temp = temp.next;
        }
        return mergedLL.next;

    }
}