// knapsack greedy(fractional)
#include<stdio.h>
#include<stdlib.h>

struct Item{
    int weight;
    int value;
};

// descending order
int cmp(const void* a, const void* b){
    double r1 = (double)(((struct Item*)a)->value)/(((struct Item*)a)->weight);

    double r2 = (double)(((struct Item*)b)->value)/(((struct Item*)b)->weight);

    if (r1 < r2) return 1;
    else return -1;
}

double fractionalKS(struct Item items[], int totalItems, int totalCapacity){
    
    // sorting the items according to the ratio
    qsort(items,totalItems,sizeof(struct Item),cmp);

    double totalVal = 0.0; // this will be returned
    double currWeight = 0.0;
    for(int i = 0; i < totalItems; i++){
        if (currWeight+items[i].weight <= totalCapacity)
        {
            currWeight += items[i].weight;
            totalVal += items[i].value;
        }
        else {
            double remainingWeight = totalCapacity - currWeight;
            totalVal += items[i].value * remainingWeight / items[i].weight;
            break;
        }

    }
    return totalVal;
}

int main(){
    
    return 0;
}

