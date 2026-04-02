// perform quick sort 

#include<stdio.h>
#include<stdlib.h>
#include <string.h>

void swap(void *a, void* b, size_t size){
    char temp[size];
    memcpy(temp,a,size);
    memcpy(a,b,size);
    memcpy(b,temp,size);
}
#define SWAP(a, b) swap(&(a), &(b), sizeof(a)) //macro function to let the compiler decipher the size of the argument automatically


int partition(int arr[], int l, int h){
    int pivot = l;
    int i = l+1, j = h;

    while (i<=j)
    {
        while (i <= h && arr[i] <= arr[pivot]) i++;
        while (j >= l && arr[j] > arr[pivot]) j--;
        if (i < j) SWAP(arr[i], arr[j]);

    }
    SWAP(arr[j],arr[pivot]);

    return j;
}

void quicksort(int arr[], int l, int h){
    if (l >= h)
    {
        return;
    }
    
    int p = partition(arr,l,h);
    quicksort(arr,l,p-1);
    quicksort(arr,p+1,h);    
}


int main(){
    int size;
    printf("Enter size of array: ");
    scanf("%d", &size);

    int *arr = (int*)malloc(size * sizeof(int));
    printf("Enter elements: ");
    for (int i = 0; i < size; i++) scanf("%d", &arr[i]);

    quicksort(arr, 0, size - 1);

    printf("Sorted array: ");
    for (int i = 0; i < size; i++) printf("%d ", arr[i]);
    printf("\n");

    free(arr);

    return 0;
}