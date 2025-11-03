class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class InsertAtMiddle{

    // Function to insert two nodes at the middle of the list
    public static void insertInMiddle(Node dummy, int val1, int val2) {
        Node slow = dummy;
        Node fast = dummy;

        // Find middle (for even count, it points just before the middle pair)
        while (fast != null && fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Insert two nodes after 'slow'
        Node first = new Node(val1);
        Node second = new Node(val2);

        first.next = second;
        second.next = slow.next;
        slow.next = first;
    }

    // Function to print list
    public static void printList(Node dummy) {
        Node current = dummy.next; // skip dummy
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Create dummy head
        Node dummy = new Node(-1);

        // Creating list: 43 → 71 → 82 → 9 → 37 → 64
        Node current = dummy;
        int[] values = {43, 71, 82, 9, 37, 64};
        for (int val : values) {
            current.next = new Node(val);
            current = current.next;
        }

        System.out.print("Original list: ");
        printList(dummy);

        // Insert values 91 and 5 in the middle
        insertInMiddle(dummy, 91, 5);

        System.out.print("After inserting in middle: ");
        printList(dummy);
    }
}
