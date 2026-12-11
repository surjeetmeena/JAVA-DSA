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
    public int getDecimalValue(ListNode head) {
        ListNode head1=head;

        int n=0;
        while(head1!=null){
            n++;
            head1=head1.next;
        }
       // n=n-1;
        int ans=0;
        int digit=0;
        n=n-1;
        while(head!=null){
            digit=head.val;
            ans=ans+(digit*(1<<n));
            //ans=ans+(digit*(int)Math.pow(2,n));
            n--;
            head=head.next;


        }
        return ans;
    }
}