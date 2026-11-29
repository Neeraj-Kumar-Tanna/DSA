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
  public int pairSum(ListNode head) {
    ListNode temp = head;
    ListNode temp2 = head;
    int cnt = 0;
    while(temp != null && temp2 != null){
      cnt++;
      temp = temp.next;
      temp2 = temp2.next.next;
    }

    int arr[] = new int[cnt];
    for(int i = 0 ; i < cnt ; i++){
      arr[i] = temp.val;
      temp = temp.next;
    }

    temp = head;
    int max = temp.val + arr[cnt-1];
    for(int i = cnt-1 ; i >= 0 ; i--){
      max = Math.max(temp.val +arr[i] , max);
      temp = temp.next;
    }

    return max;

  }
}