// perfoem merge sort

#include<stdio.h>
#include<stdlib.h>

void merge(int arr[], int l, int mid, int h){

    // the size of the two temporary arrays
    int n1 = mid-l+1;
    int n2 = h-mid;

    // creating two temporary arrays
    int* L =(int*)malloc(n1 * sizeof(int));
    int* R =(int*)malloc(n2 * sizeof(int));

    // copying from the main array to the temporary arrays
    for(int i = 0; i < n1; i++){
        L[i] = arr[l+i];
    }
    for(int i = 0; i < n2; i++){
        R[i] = arr[mid+1+i];
    }

    // now the main merging logic while maintaining the ascending order of integers
    int k = l, i = 0, j = 0;
    while (i < n1 && j < n2)
    {
        if (L[i] <= R[j])
        {
            arr[k++] = L[i++];
        }
        else{
            arr[k++] = R[j++];
        }
        
    }
    while (i < n1)
    {
        arr[k++] = L[i++];
    }
    while (j < n2)
    {
        arr[k++] = R[j++];
    }

    // freeing the temporary arrays
    free(L);free(R);
}


void mergesort(int arr[], int l, int h){
    if(l >= h)   return;

    int mid = (l+h)/2;
    mergesort(arr,l,mid);
    mergesort(arr,mid+1,h);
    merge(arr,l,mid,h);
}


void printArray(int arr[], int size) {
    for (int i = 0; i < size; i++) {
        printf("%d ", arr[i]);
    }
    printf("\n");
}


int main(){
    int size;
    printf("Enter size of array: ");
    scanf("%d", &size);

    int *arr = (int*)malloc(size * sizeof(int));
    if (arr == NULL) {
        printf("Memory allocation failed!\n");
        return 1;
    }

    printf("Enter elements: ");
    for (int i = 0; i < size; i++) {
        scanf("%d", &arr[i]);
    }

    mergesort(arr, 0, size - 1);

    printf("Sorted array: ");
    printArray(arr, size);

    free(arr);
    return 0;
}