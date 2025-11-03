class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class ReverseDuringTraversal {

    // Function to reverse and traverse simultaneously
    public static Node reverseLinkedList(Node head) {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node next = curr.next; // Save next
            curr.next = prev;      // Reverse link
            prev = curr;           // Move prev
            curr = next;           // Move curr
        }

        return prev; // New head after reversal
    }

    // Function to print linked list
    public static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Creating list: 1 -> 2 -> 3 -> 4 -> 5
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        System.out.print("Original list: ");
        printList(head);

        // Reverse while traversing
        head = reverseLinkedList(head);

        System.out.print("Reversed list: ");
        printList(head);
    }
}
