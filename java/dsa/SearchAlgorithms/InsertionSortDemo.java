// import mypkg.*;

class InsertionSort {
    int[] arr;
    InsertionSort(int[] arr){
        this.arr = arr;
    }

    void sortArray() {
        int n = arr.length;

        for(int start = 1; start < n; start++) {
            int key = arr[start];
            int key_pos = start;

            for (int idx = start - 1; idx >= 0; idx--) {
                if(key < arr[idx]) {
                    key_pos = idx+1;

                    int temp = arr[key_pos];
                    arr[key_pos] = arr[idx];
                    arr[idx] = temp;
                }
            }

        }
    }

    void sortArrayRefined() {
        int n = arr.length;

        for(int start = 1; start < n; start++) {
            int key = arr[start];

            int idx = start - 1;
            while (idx >= 0 && key < arr[idx]) {
                arr[idx+1] = arr[idx];
                idx--;
            }
            arr[idx+1] = key;

        }

    }
}

public class InsertionSortDemo {
    public static void main(String[] args) {
        int[] arr = {42, 11, 7, 89, 23, 15};

        InsertionSort obj = new InsertionSort(arr);
        // obj.sortArray();
        obj.sortArrayRefined();
        System.out.println("Sorted Array is: " + mypkg.Utils.returnArray(arr));


        // int [] arr1 = mypkg.Utils.genIntArray(100, 10000);
        // mypkg.Utils.printArray(arr1);
        // // InsertionSort obj = new InsertionSort(arr1);
        // obj = new InsertionSort(arr1);
        // obj.sortArray();
        // System.out.println("\nSorted Array is: \n" + mypkg.Utils.returnArray(arr1));


    }
}
