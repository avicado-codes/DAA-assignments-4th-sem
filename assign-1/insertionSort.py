# 3. Perform insertion sort, selection sort and bubble sort on the following unsorted array:  {28, 12, 15, 13, 25}

def insertionSort(lst, n:int):
    for i in range(1,n):
        key = lst[i]
        j = i-1
        while j >= 0 and lst[j] > key:
            lst[j + 1] = lst[j]
            j -= 1
        lst[j + 1] = key

    return lst

lst = [int(_) for _ in input("Enter elements: ").split()]
sortedLst = insertionSort(lst, len(lst))
print(sortedLst)
    


