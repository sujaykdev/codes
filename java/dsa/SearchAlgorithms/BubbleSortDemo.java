// import mypkg.*;

class BubbleSort {
    int[] lst;

    BubbleSort(int[] lst) {
        this.lst = lst;
    }

    void sortArray() {
        int n = lst.length;
        int last = n - 1;

        while (last > 0) {
            int idx = 0;
            int temp = 0;

            while (idx < n-1) {
                if (lst[idx] > lst[idx+1]) {
                    temp = lst[idx];
                    lst[idx] = lst[idx+1];
                    lst[idx+1] = temp;
                } 
                idx++;
            }
            last--;
        }
    }
}


public class BubbleSortDemo {
    public static void main(String[] args) {
        int[] arr = {42, 11, 7, 89, 23, 15};
        BubbleSort obj = new BubbleSort(arr);

        obj.sortArray();
        System.out.print("Sorted Array is: ");
        mypkg.Utils.printArray(arr);
    }
}