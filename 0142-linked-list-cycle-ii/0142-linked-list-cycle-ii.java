/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode temp=head;
        int index=0;
        HashMap<ListNode,Integer>map=new HashMap<>();
        while(temp!=null){
            if(map.containsKey(temp)){
                return  temp;
                            
            }
            map.put(temp,index);
            index++;
            temp=temp.next;
        }
        return null;
    }
}