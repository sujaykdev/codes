# def bubblesort(arr: list, order: int)-> list:
def bubblesort(arr: list)-> list:
    n = len(arr)

    # if order >= 0:
    #     last = n - 1
    #     cond1 = last > 0
    #     cond2 = arr[idx] > arr[idx+1]
    #     var = -1
    # else:
    #     last = 0
    #     cond1 = last < n - 1
    #     cond2 = arr[idx] > arr[idx+1]
    #     var = 1

    # while cond1:
    #     idx = 0
    #     temp = 0
    #     while idx < n:
    #         if cond2:
    #             temp = arr[idx]
    #             arr[idx] = arr[idx+1]
    #             arr[idx+1] = temp
    #         idx += 1

    #     last += var

    n = len(arr)
    last = n - 1

    while last >= 0:
        idx = 0
        temp = 0
        while idx < n-1:
            if arr[idx] > arr[idx+1]:
                temp = arr[idx]
                arr[idx] = arr[idx+1]
                arr[idx+1] = temp
            idx += 1
        last -= 1

    return arr







if __name__ =="__main__":
    # lst_str = input("Enter a List: ")
    lst = [42, 11, 7, 89, 23, 15]
    # lst = list(map(int, lst_str.split()))
    # print("Enter a postive number for ascending order or a negative number for descending order:", end='')
    # order = int(input())

    result = bubblesort(lst)
    # result = bubblesort(lst, order)
    print(result)