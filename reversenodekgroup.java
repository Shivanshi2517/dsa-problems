
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        // Step 1: Check if k nodes are available
        ListNode curr = head;
        int count = 0;

        while (curr != null && count < k) {
            curr = curr.next;
            count++;
        }

        // If fewer than k nodes remain, don't reverse
        if (count < k) {
            return head;
        }

        // Step 2: Reverse the k nodes
        ListNode prev = null;
        curr = head;

        for (int i = 0; i < k; i++) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // Step 3: Connect to the next group
        head.next = reverseKGroup(curr, k);

        return prev;
    }
}
