public class Solution {

    public ListNode reverseKGroup(ListNode head, int k) {
        /**
         * Initializing variables to keep track of different things.
         */
        /**
         * ptr will iterate over the entire list
         */
        ListNode ptr = head;
        /**
         * After reversing a group of k nodes, ktail acts as a pointer to the last node
         * of the previously reversed segment(as in, the node just before the current k
         * node block which will be reversed later in the method). This allows for
         * seamless connection between the end of that segment and the new head of the
         * just-reversed group
         */
        ListNode ktail = null;
        ListNode newHead = null;

        while (ptr != null) {
            int count = 0;
            ptr = head;

            /**
             * whether count<k, then keep updating count
             */
            while (count < k && ptr != null) {
                ptr = ptr.next;
                count++;
            }
            /**
             * if count==k, reverse k segment in the linked listuijsing helper method.
             */
            if (count == k) {
                ListNode revHead = reverseLinkedList(head, k);
                /**
                 * edge case covering first iteration scenario in the very beginning
                 */
                if (newHead == null) {
                    newHead = revHead;
                }
                /**
                 * if ktail !=null, this means that ktail value will points towards the new
                 * reversed node value. In other words, it connects ktail.next to revHead, which
                 * is the head of the newly reversed group.
                 */
                if (ktail != null) {
                    ktail.next = revHead;
                }
                /**
                 * ktail is updated to point to the current head, which at this moment
                 * represents the end of the reversed segment. This way, in the next iteration,
                 * it can correctly link back to any new reversed segment.
                 */
                ktail = head;
                head = ptr;
            }
        }
        if (ktail != null) {
            ktail.next = head;
        }
        return (newHead == null) ? head : newHead;

    }

    private ListNode reverseLinkedList(ListNode head, int k) {
        ListNode newHead = null;
        ListNode ptr = head;

        while (k > 0) {
            /**
             * Core logic of reversing a linked list. We only do it for 'k' part
             */
            ListNode nextNode = ptr.next;
            ptr.next = newHead;
            newHead = ptr;
            ptr = nextNode;

            k--;
        }
        return newHead;
    }

}
