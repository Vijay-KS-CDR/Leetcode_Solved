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
    private boolean cycle(ListNode head){
        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast) return true;
        }
        return false;
    }
    public ListNode detectCycle(ListNode head) {
        if(!cycle(head)) return null;
        HashSet<ListNode> set = new HashSet<>();
        ListNode slow = head;
        while(slow!=null){
            if(set.contains(slow)){
                return slow;
            }
            else{
                set.add(slow);
            }
            slow = slow.next;
        }
        return head;
    }
}