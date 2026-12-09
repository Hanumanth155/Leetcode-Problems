/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode temp1 = headA;
        ListNode temp2 = headB;
        ListNode res = new ListNode(0);
        ListNode curr = res;
        HashSet<ListNode> set1 = new HashSet<>();
        HashSet<ListNode> set2 = new HashSet<>();
        while(headA!=null){
            set1.add(headA);
            headA = headA.next;
        }
        while(headB!=null){
            if(set1.contains(headB)){
                return headB;
            }
            set2.add(headB);
            headB = headB.next;
        }
        return null;
    }
}