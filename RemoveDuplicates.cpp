#include <stdio.h>
#include <stdlib.h>

// Definition of the node
typedef struct Node {
    int data;
    struct Node* next;
} Node;

// Function to remove duplicates and return count of distinct elements
int removeDuplicates(Node* head) {
    if (head == NULL) return 0;

    Node* current = head;
    int count = 1; // First element is always counted

    while (current->next != NULL) {
        if (current->data == current->next->data) {
            // Duplicate found, delete next node
            Node* temp = current->next;
            current->next = temp->next;
            free(temp);
        } else {
            current = current->next;
            count++;
        }
    }
    return count;
}

// Utility function to insert at end
Node* insertEnd(Node* head, int data) {
    Node* newNode = (Node*)malloc(sizeof(Node));
    newNode->data = data;
    newNode->next = NULL;

    if (head == NULL) return newNode;

    Node* temp = head;
    while (temp->next != NULL)
        temp = temp->next;
    temp->next = newNode;
    return head;
}

// Utility function to print the list
void printList(Node* head) {
    while (head != NULL) {
        printf("%d ", head->data);
        head = head->next;
    }
    printf("\n");
}

// Example usage
int main() {
    Node* head = NULL;

    // Creating sorted list with duplicates: 1 1 2 3 3 4 5 5 5
    int values[] = {1, 1, 2, 3, 3, 4, 5, 5, 5};
    int n = sizeof(values)/sizeof(values[0]);

    for (int i = 0; i < n; i++)
        head = insertEnd(head, values[i]);

    printf("Original list: ");
    printList(head);

    int distinct = removeDuplicates(head);

    printf("List after removing duplicates: ");
    printList(head);

    printf("Number of distinct elements: %d\n", distinct);

    return 0;
}
