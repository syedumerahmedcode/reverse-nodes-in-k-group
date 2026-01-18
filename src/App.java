import java.util.Stack;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        /**
         * Given the head of a linked list, reverse the nodes of the list k at a time,
         * and return the modified list.
         * 
         * k is a positive integer and is less than or equal to the length of the linked
         * list. If the number of nodes is not a multiple of k then left-out nodes, in
         * the end, should remain as it is.
         * 
         * You may not alter the values in the list's nodes, only nodes themselves may
         * be changed.
         * 
         * 
         * 
         * Example 1:
         * 
         * Input: head = [1,2,3,4,5], k = 2
         * Output: [2,1,4,3,5]
         * 
         * Example 2:
         * 
         * Input: head = [1,2,3,4,5], k = 3
         * Output: [3,2,1,4,5]
         * 
         */

        ListNode list = new ListNode(1);
        ListNode node2 = new ListNode(2);
        ListNode node3 = new ListNode(3);
        ListNode node4 = new ListNode(4);
        ListNode node5 = new ListNode(5);
        list.next = node2; // 1 -> 2
        node2.next = node3; // 2 -> 3
        node3.next = node4; // 3 -> 4
        node4.next = node5; // 4 -> 5
        System.out.println("The given list is:");
        printList(list);
        int k = 2;
        System.out.println("And the value of k is:" + k);
        Solution solution = new Solution();
        ListNode result = solution.reverseKGroup(list, k);

        System.out.println("The result list is:");
        printList(result);

    }

    public static void printReverse(ListNode head) {
        Stack<Integer> stack = new Stack<>();

        // Push elements onto the stack
        ListNode current = head;
        while (current != null) {
            stack.push(current.val);
            current = current.next;
        }

        // Pop elements to display in reverse order
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
        }
        System.out.println();
    }

    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val + " ");
            current = current.next;
        }
        System.out.println();
    }
}
