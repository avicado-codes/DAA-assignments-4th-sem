// perform bubble sort, insertion sort and selection sort

#include<stdio.h>
#include<stdlib.h>

void bubbleSort(int arr[], int size){
    for(int i = 0; i <= size-2; i++){
        int swapped = 0;
        for(int j = 0; j <= size-i-2; j++){
            if (arr[j] > arr[j+1])
            {
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;

                swapped = 1;
            }
            
        }
        if (!swapped)
            {
                break;
            }
    }
}

void insertionSort(int arr[], int size){
    for (int i = 1; i < size; i++)
    {
        int key = arr[i];
        int j = i-1;

        while(j >= 0 && arr[j] > key){
            arr[j+1] = arr[j];
            j--;
        }

        arr[j+1] = key;
    }
    
}

void selectionSort(int arr[], int size){
    for (int i = 0; i < size-1; i++)
    {
        int minIdx = i;
        for(int j = i+1; j < size; j++){
            if (arr[j] < arr[minIdx])
            {
                minIdx = j;
            }
        }
        int temp = arr[minIdx];
        arr[minIdx] = arr[i];
        arr[i] = temp;
    }
    
}

void printArray(int arr[], int size) {
    for (int i = 0; i < size; i++) {
        printf("%d ", arr[i]);
    }
    printf("\n");
}

int main(){
    int size;

    // Bubble Sort
    printf("Enter size of array for Bubble Sort: ");
    scanf("%d", &size);
    int *bubbleArr = (int*)malloc(size * sizeof(int));
    printf("Enter elements: ");
    for (int i = 0; i < size; i++) scanf("%d", bubbleArr + i);
    bubbleSort(bubbleArr, size);
    printf("Bubble Sort result: ");
    printArray(bubbleArr, size);
    free(bubbleArr);

    // Insertion Sort
    printf("\nEnter size of array for Insertion Sort: ");
    scanf("%d", &size);
    int *insertionArr = (int*)malloc(size * sizeof(int));
    printf("Enter elements: ");
    for (int i = 0; i < size; i++) scanf("%d", insertionArr + i);
    insertionSort(insertionArr, size);
    printf("Insertion Sort result: ");
    printArray(insertionArr, size);
    free(insertionArr);

    // Selection Sort
    printf("\nEnter size of array for Selection Sort: ");
    scanf("%d", &size);
    int *selectionArr = (int*)malloc(size * sizeof(int));
    printf("Enter elements: ");
    for (int i = 0; i < size; i++) scanf("%d", selectionArr + i);
    selectionSort(selectionArr, size);
    printf("Selection Sort result: ");
    printArray(selectionArr, size);
    free(selectionArr);
    
    return 0;
}
