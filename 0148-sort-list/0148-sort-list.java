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
    ListNode findMid(ListNode head){
        ListNode slow=head;
        ListNode fast=head.next;

        while(fast!=null&&fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        
        return slow;
        
    }
    //=======================================
    ListNode sort(ListNode left,ListNode right){
        if(left==null)return right;
        if(right==null)return left;
        ListNode head;
        ListNode curr;
        if(left.val<=right.val){
            head=left;
            left=left.next;
        }else{
            head=right;
            right=right.next;
        }
        curr=head;
        
        while(left!=null&&right!=null){
            if(left.val<=right.val){
                curr.next=left;
                left=left.next;
                
            }else{
                curr.next=right;
                right=right.next;
            }
            curr=curr.next;
        }
        while(left!=null){
            curr.next=left;
            left=left.next;
            curr=curr.next;
        }
        while(right!=null){
            curr.next=right;
            right=right.next;
            curr=curr.next;
        }
        return head;
    }
    //=======================================
    ListNode solve(ListNode head){
        if(head==null||head.next==null){
            return head;
        }
        ListNode mid=findMid(head);
        ListNode nextMid=mid.next;
        mid.next=null;
       ListNode left= solve(head);
        ListNode right=solve(nextMid);
        return sort(left,right);
    
    }
    //============================================
    public ListNode sortList(ListNode head) {
        if(head==null||head.next==null){
            return head;
        }
       ListNode and= solve(head);
       return and;
    }

}