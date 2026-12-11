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

        int ans=0;
        int digit=0;
        while(head!=null){
            digit=head.val;

            ans=ans*2+digit;
            
        
            head=head.next;


        }
        return ans;
    }
}