#include <stdio.h>
#include <stdlib.h>

#define MAX 15
int stack[MAX], top = -1;


void push(int item) {
    if (top == MAX - 1) {
        printf("Stack Overflow\n");
    } else {
        stack[++top] = item;
        printf("Item %d pushed\n", item);
    }
}


void pop() {
    if (top == -1) {
        printf("Stack Underflow\n");
    } else {
        printf("Item %d popped\n", stack[top--]);
    }
}


void display() {
    if (top == -1) {
        printf("Stack is empty\n");
    } else {
        printf("Stack contents:\n");
        for (int i = top; i >= 0; i--) {
            printf("%d\n", stack[i]);
        }
    }
}

int main() {
    int ch, item;

    do {
        printf("\n1: Push");
        printf("\n2: Pop");
        printf("\n3: Display");
        printf("\n4: Exit");
        printf("\nEnter your choice: ");
        scanf("%d", &ch);

        switch (ch) {
            case 1:
                printf("Enter item to be pushed: ");
                scanf("%d", &item);
                push(item);
                break;
            case 2:
                pop();
                break;
            case 3:
                display();
                break;
            case 4:
                printf("Exiting program.\n");
                exit(0);
            default:
                printf("Wrong choice!\n");
        }
    } while (ch != 4);

    return 0;
}