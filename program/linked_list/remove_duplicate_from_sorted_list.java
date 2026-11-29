Problem no -83
  Remove duplicates from sorted list 
  
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        // Start with a pointer at the head of the list
        ListNode current = head;

        // Traverse until the end of the list
        while (current != null && current.next != null) {
            if (current.val == current.next.val) {
                // Skip the duplicate node
                current.next = current.next.next;
            } else {
                // Move to the next distinct element
                current = current.next;
            }
        }

        // Return the original head of the modified list
        return head;
    }
}


//output:
Input: head = [1,1,2]
Output: [1,2]

Input: head = [1,1,2,3,3]
Output: [1,2,3]
