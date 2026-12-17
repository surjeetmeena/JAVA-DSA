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
        ListNode newNode=new ListNode(0);
        ListNode ans=newNode;
        int carr=0;

        while(l1!=null||l2!=null||carr!=0){
            int sum=carr;

            if(l1!=null){
                sum=sum+l1.val;
                l1=l1.next;
            }
            if(l2!=null){
                sum=sum+l2.val;
                l2=l2.next;
            }
            
            carr=sum/10;
            sum=sum%10;
            
            
            ans.next=new ListNode(sum);
            ans=ans.next;

        }
        return newNode.next;

    }
}