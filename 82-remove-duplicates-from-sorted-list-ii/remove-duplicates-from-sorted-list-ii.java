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
    public ListNode deleteDuplicates(ListNode head) {
      ListNode prev = head;
      ListNode cur = head;

      while(cur != null && cur.next != null){
        boolean isDup = false;
        while(cur.next != null && cur.val == cur.next.val){
          isDup = true;
          cur = cur.next;
        }

        if(isDup){
          if(cur.val == head.val){
            head = cur.next;
            prev = head;
            cur = cur.next;
          }
          else{
            prev.next = cur.next;
            cur = cur.next;
          }
        }
        else{
          if(cur == head){
            prev = head;
            cur = prev.next;
          }
          else{
            prev = prev.next;
            cur = cur.next;
          }
        }
      }

      return head;
    }
}