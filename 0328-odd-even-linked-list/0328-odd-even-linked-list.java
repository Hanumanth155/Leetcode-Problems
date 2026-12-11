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
    public ListNode oddEvenList(ListNode head) {
        // ListNode l = head;

        // ArrayList<Integer> a = new ArrayList<>();
        // while(head!=null){
        //     a.add(head.val);
        //     head = head.next;
        // }
        // head=l;
        // int i;
        // for(i=0;i<a.size();i=i+2){
        //     head.val = a.get(i);
        //     head = head.next;
        //     // System.out.print(head.val+" ");
        // }
        
        // for(i=1;i<a.size();i=i+2){
        //     head.val = a.get(i);
        //     head = head.next;
        //     // System.out.print(head.val+" ");
        // }
        
        // head=l;
        // return head;

        if(head==null || head.next==null){
            return head;
        }
        ListNode even = head;
        ListNode odd = head.next;
        ListNode evenHead = odd;
        while (odd != null && odd.next != null) {
            even.next = odd.next;
            even = even.next;
            odd.next = even.next;
            odd = odd.next;
        }
        even.next = evenHead;
        return head;
    }
}