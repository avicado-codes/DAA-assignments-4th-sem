// perform linear search

#include<stdio.h>
#include<stdbool.h>
#include<stdlib.h>

int linearSearch(int arr[], int size, int key){
    
    for(int i = 0; i < size; i++){
        if (arr[i] == key)
        {
            return i;
        }
    
    }
    return -1;
    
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

    int idx = linearSearch(arr,size,key);
    
    if (idx != -1)
    {
        printf("Key found at %d.",idx);
    }
    else{
        printf("Key not found.");
    }
    
    
    return 0;
}

