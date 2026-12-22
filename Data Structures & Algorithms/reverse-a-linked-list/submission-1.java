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
    public ListNode reverseList(ListNode head) {
      ListNode emptySet = null;

      while(head != null){
        ListNode nextNode = head.next;
        head.next = emptySet;
        emptySet = head;
        head = nextNode;
      }
      return emptySet;

    }
}

//head = [0,1,2,3]
