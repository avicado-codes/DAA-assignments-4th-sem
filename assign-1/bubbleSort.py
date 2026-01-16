# 3. Perform insertion sort, selection sort and bubble sort on the following unsorted array:  {28, 12, 15, 13, 25}

def bubbleSort(lst, n:int):
    for i in range(n-2):
        swapped = False
        for j in range(n-i-1):
            if lst[j] > lst[j + 1]:
                lst[j], lst[j + 1] = lst[j + 1], lst[j]  
                swapped = True
        if not swapped:
            break
    return lst

lst = [int(_) for _ in input("Enter elements: ").split()]
sortedLst = bubbleSort(lst, len(lst))
print(sortedLst)

