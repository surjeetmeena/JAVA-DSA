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
            ListNode pont=newNode;
            int carr=0;
        while(l1!=null&&l2!=null){
            int sum=l1.val+l2.val+carr;
            if(sum>=10){
                int put=sum%10;
                pont.next=new ListNode(put);
                pont=pont.next;
                // newNode.val=put;
                 carr=sum/10;
            }else{
                carr=0;
                pont.next=new ListNode(sum);
                pont=pont.next;
            } 
            l1=l1.next;
            l2=l2.next;
        }
        
            //first loop 
                    while(l1!=null){
            int sum=l1.val+carr;
            if(sum>=10){
                int put=sum%10;
                pont.next=new ListNode(put);
                pont=pont.next;
                // newNode.val=put;
                 carr=sum/10;
            }else{
                carr=0;
                pont.next=new ListNode(sum);
                pont=pont.next;
            } 
                 l1=l1.next;
                    }

        


            //second
                    while(l2!=null){
            int sum=l2.val+carr;
            if(sum>=10){
                int put=sum%10;
                pont.next=new ListNode(put);
                pont=pont.next;
                // newNode.val=put;
                 carr=sum/10;
            }else{
                carr=0;
                pont.next=new ListNode(sum);
                pont=pont.next;
            } 
                 l2=l2.next;
                    }

if(carr>0){
    pont.next=new ListNode(carr);
    
}


            

            //end second


            return newNode.next;

    }
}