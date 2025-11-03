#include <stdio.h>

void insertionSort(int A[], int n) {
    int i, j, key;
    for (i = 1; i < n; i++) {
        key = A[i];
        j = i - 1;
        while (j >= 0 && A[j] > key) {
            A[j + 1] = A[j];
            j--;
        }
        A[j + 1] = key;
    }
}

int main() {
    int A[1000];
    int i;

    printf("Enter 1000 elements:\n");
    for (i = 0; i < 1000; i++) {
        scanf("%d", &A[i]);
    }

    insertionSort(A, 1000);

    // Optional: Print sorted array
    printf("Sorted array:\n");
    for (i = 0; i < 1000; i++) {
        printf("%d ", A[i]);
    }
    printf("\n");

    return 0;
}
