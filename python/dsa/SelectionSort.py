import sys
import random
import time

def getArray(n: int)-> list:
    lst = []
    for i in range(n):
        ele = random.randint(0, sys.maxsize)
        lst.append(ele)
    
    
    return lst

# def SelectionSort(arr: list, order: int)-> list:
def SelectionSort(arr: list)-> list:
    n = len(arr)
    # idx: int
    # last: int
    # max: int

    # if order >= 0:
    #     last = n - 1
    #     cond1 = last > 0
    #     cond2 = max > arr[idx]
    #     var = -1
    # else:
    #     last = 0
    #     cond1 = last < n - 1
    #     cond2 = max < arr[idx]
    #     var = 1

    last = n - 1
    while last > 0:
        max = arr[0]
        max_pos =0
        temp = 0
        idx = 1
        # print("*Outer Loop:", n - last)
        while idx <= last:
            if max < arr[idx]:
                max = arr[idx]
                max_pos = idx
            idx +=1
            # print(arr)
        
        # print("Before Swap--> max:", max, "arr[max_pos]:", arr[max_pos], "max_pos:", max_pos, "arr[last]:", arr[last], "last:", last)
        if arr[max_pos] > arr[last]:
            temp = arr[max_pos]
            arr[max_pos] = arr[last]
            arr[last] = temp
        # print("After Swap--> max:", max, "arr[max_pos]:", arr[max_pos], "max_pos:", max_pos, "arr[last]:", arr[last], "last:", last)
        last -= 1
        # print(arr,'\n')

    return arr      

if __name__ == "__main__":
    # lst = list(map(int, input("Enter a list: ").split()))
    lst = [42, 11, 7, 89, 23, 15]
    # print("Enter a postive number for ascending order or a negative number for descending order: ", end='')
    # order = int(input())
    # result = SelectionSort(lst, order)
    result = SelectionSort(lst)
    print(result)

    start_time = time.perf_counter()
    lst1 = getArray(100000)
    end_time = time.perf_counter()
    print("Execution time:", (end_time - start_time), 's')