// perform binary search

#include<stdio.h>
#include<stdbool.h>
#include<stdlib.h>

int binarySearch(int arr[], int l, int h, int key){
    int mid = (l+h)/2;

    if (l > h) 
    {
        return -1; // not found condition
    }
    
    // main search logic
    if (arr[mid] == key)
    {
        return mid;
    }
    else if(arr[mid] > key){
        return binarySearch(arr, l, mid-1, key);
    }
    else{
        return binarySearch(arr, mid+1, h, key);
    }
    
}

int main(){
    int size;
    printf("Enter the size of the array: ");
    scanf("%d",&size);

    printf("Enter the elements: ");
    int* arr = (int*)malloc(size*sizeof(int));
    for(int i = 0; i < size; i++){
        scanf("%d",(arr+i));
    }

    int key;
    printf("Enter the key: ");
    scanf("%d",&key);

    int idx = binarySearch(arr,0,size-1,key);
    
    if (idx != -1)
    {
        printf("Key found at %d.",idx);
    }
    else{
        printf("Key not found.");
    }
    
    return 0;
}