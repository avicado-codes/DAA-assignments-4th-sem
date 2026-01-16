# 3. Perform insertion sort, selection sort and bubble sort on the following unsorted array:  {28, 12, 15, 13, 25}

def selectionSort(lst, n:int):
    for i in range(n - 1):
        minIndex = i

        for j in range(i + 1, n):
            if lst[j] < lst[minIndex]:
                minIndex = j
        
        # swapping only if a smaller element was found
        if minIndex != i:
            lst[i], lst[minIndex] = lst[minIndex], lst[i]
    return lst

lst = [int(_) for _ in input("Enter elements: ").split()]
sortedLst = selectionSort(lst, len(lst))
print(sortedLst)
