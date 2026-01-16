# 2. Perform binary search on the array: {12, 13, 18, 20, 23} with key = 14. 

def binarySearch(lst, low:int, high:int, key:int):

    if low > high:
        return -1

    mid = (low+high)//2

    if lst[mid] == key:
        return mid
    elif lst[mid] > key:
        return binarySearch(lst, low, mid, key)
    else:
        return binarySearch(lst, mid+1, high, key)


lst = [int(_) for _ in input("Enter elements: ").split()]
key = int(input("Enter the element you want to find: "))
index = binarySearch(lst, 0, len(lst)-1, key)

if index>-1:
    print(f"Key {key} found at index {index}")
else:
    print(f"Key not found!")
