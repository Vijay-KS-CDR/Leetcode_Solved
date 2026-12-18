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
    public void reorderList(ListNode head) {
        ArrayList<ListNode> lst = new ArrayList<>();
        ListNode temp = head;
        while(temp!=null){
            lst.add(temp);
            temp=temp.next;
        }
        int i=0;
        int j=lst.size()-1;
        ArrayList<ListNode> ans = new ArrayList<>();
        while(i<j){
            ans.add(lst.get(i));
            ans.add(lst.get(j));
            i++;
            j--;
        }
        if(i==j){
            ans.add(lst.get(i));
        }
        int k;
        for(k=0;k<ans.size()-1;k++){
            ans.get(k).next=ans.get(k+1);
        }
        ans.get(k).next=null;
        head = ans.get(0);
    }
}