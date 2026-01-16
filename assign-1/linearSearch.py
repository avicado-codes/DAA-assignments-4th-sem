# 1. Perform linear search on the array: {5, 7, 13,15,17} with key = 13.

def linearSearch(n:int, key:int, lst):
    for i in range(n):
        if lst[i] == key:
            return i

    # if element not found
    return -1;    

lst = [int(x) for x in input("Enter elements of the list: ").split()]
key = int(input("Enter the element you want to find: "))
index = linearSearch(len(lst), key, lst)

if index>-1:
    print(f"Key {key} found at index {index}")
else:
    print(f"Key not found!")