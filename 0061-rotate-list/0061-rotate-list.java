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
    public ListNode rotateRight(ListNode head, int k) {
        if(k==0){
            return head;
        }
        if(head==null||head.next==null){
            return head;
        }
        ListNode temp=head;
        int size=0;
        while(temp!=null){
            size++;
            temp=temp.next;
        }
        if(k>size){
            k=k%size;
            if(k==0){
                return head;
            }
        }
        ListNode curr=head;
        ListNode pre=null;
        ListNode next=null;
        while(curr!=null){
            next=curr.next;
            curr.next=pre;
            pre=curr;
            curr=next;
        }
        ListNode move=pre;
        for(int i=1; i<k; i++){
            move=move.next;
        }
        ListNode startss=move.next;//second list ka first node
        move.next=null;//connection thod diya 

        ListNode pre1=null;
        ListNode next1=null;
        ListNode curr1=pre;
        while(curr1!=null){
            next1=curr1.next;
             curr1.next=pre1;
             pre1=curr1;
             curr1=next1;
        }
        ListNode pre2=null;
        ListNode next2=null;
        ListNode curr2=startss;
        while(curr2!=null){
            next2=curr2.next;
            curr2.next=pre2;
            pre2=curr2;
            curr2=next2;
        }
        pre.next=pre2;
        return pre1;
        
        


        
    }
}