package linkedlists;

public class ReverseLinkedList {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode current = head;
        while (current != null) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }

    public static ListNode reverseListRecursive(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode newHead = reverseListRecursive(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }

    private static ListNode buildList(int[] vals) {
        if (vals.length == 0) return null;
        ListNode head = new ListNode(vals[0]);
        ListNode current = head;
        for (int i = 1; i < vals.length; i++) {
            current.next = new ListNode(vals[i]);
            current = current.next;
        }
        return head;
    }

    private static String listToString(ListNode head) {
        StringBuilder sb = new StringBuilder("[");
        while (head != null) {
            sb.append(head.val);
            if (head.next != null) sb.append(", ");
            head = head.next;
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        // Test 1: Iterative reversal
        ListNode list1 = buildList(new int[]{1, 2, 3, 4, 5});
        ListNode rev1 = reverseList(list1);
        System.out.println("Test 1 (iterative): " + listToString(rev1) + " (expected [5, 4, 3, 2, 1])");

        // Test 2: Recursive reversal
        ListNode list2 = buildList(new int[]{1, 2, 3, 4, 5});
        ListNode rev2 = reverseListRecursive(list2);
        System.out.println("Test 2 (recursive): " + listToString(rev2) + " (expected [5, 4, 3, 2, 1])");

        // Test 3: Single element
        ListNode list3 = buildList(new int[]{42});
        System.out.println("Test 3 (single):    " + listToString(reverseList(list3)) + " (expected [42])");

        // Test 4: Empty list
        System.out.println("Test 4 (empty):     " + listToString(reverseList(null)) + " (expected [])");

        // Test 5: Two elements
        ListNode list5 = buildList(new int[]{1, 2});
        System.out.println("Test 5 (two):       " + listToString(reverseList(list5)) + " (expected [2, 1])");
    }
}
