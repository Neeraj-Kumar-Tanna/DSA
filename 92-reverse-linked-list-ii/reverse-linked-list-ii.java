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
    public ListNode reverseBetween(ListNode head, int left, int right) {
      int cnt = 1;
      ListNode temp = head;
      ListNode bl = null;
      while(temp != null){

        if(cnt == left){
          ListNode l = temp;
          ListNode prev = temp;
          temp = temp.next;
          cnt++;
          while(cnt <= right){
            ListNode next_ = temp.next;
            temp.next = prev;
            prev = temp;
            temp = next_;
            cnt++;
          }
          l.next = temp;
          if(bl != null){
            bl.next = prev;
          }
          else{
            head = prev;
          }
        }
        else{
          cnt++;
          bl = temp;
          temp = temp.next;
        }
      }

      return head;
    }
}