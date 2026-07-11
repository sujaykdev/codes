// import java.util.logging.Logger;
// import java.util.logging.Level;
// import java.util.logging.Handler;
// import java.util.logging.ConsoleHandler;
// import mypkg.*;

class SelectionSortBack {
    // private static final Logger logger = Logger.getLogger(SelectionSortBack.class.getName());

    int[] arr;

    SelectionSortBack(int[] arr) {
        this.arr = arr;
    }

    void sortArrayBack() {
        int n = arr.length;
        
        // logger.info("Started sorting...");
        // logger.finest("this is finest message.");
        for(int last = n - 1; last > 0; last--) {
            int max = arr[0];
            int max_pos = 0;
            int temp = 0;
            
            // System.out.println("*Outer Loop " + (n - last));
            for(int idx = 1; idx < last; idx++) {
            // System.out.println("*Inner Loop " + (idx+1));
                // System.out.println("Before if--> max: " + max + " arr[idx]: " + arr[idx] + " idx: " + idx);
                if (max < arr[idx]) {
                    max = arr[idx];
                    max_pos = idx;
                }
                // System.out.println("After if--> max: " + max + " arr[idx]: " + arr[idx] + " idx: " + idx);
                // logger.finest("inside for for:" + mypkg.Utils.returnArray(arr));
            }



            // System.out.println("Before swap--> max: " + max + " arr[last]: " + arr[last] + " last: " + last + " arr[max_pos]: " + arr[max_pos] + " max_pos: " + max_pos);
            if (arr[max_pos] > arr[last]) {
                temp = arr[max_pos];
                arr[max_pos] = arr[last];
                arr[last] = temp;
            }
            // System.out.println("After swap--> max: " + max + " arr[last]: " + arr[last] + " last: " + last + " arr[max_pos]: " + arr[max_pos] + " max_pos: " + max_pos);
            // logger.fine("inside for -> my Array:" + mypkg.Utils.returnArray(arr));
        }
    }
}

class SelectionSortFront {
    int[] arr;

    SelectionSortFront(int[] arr) {
        this.arr = arr;
    }

    void sortArrayFront() {
        int n = arr.length;

        for (int first = 0; first < n-1; first++) {
            int min = arr[first];
            int min_pos = first;
            int temp = 0;

            for(int idx = first; idx < n; idx++) {
                if (min > arr[idx]) {
                    min = arr[idx];
                    min_pos = idx;
                }
            }

            if (arr[min_pos] < arr[first]) {
                temp = arr[min_pos];
                arr[min_pos] = arr[first];
                arr[first] = temp;
            }
        }
    }
}


public class SelectionSortDemo {
    // private static final Logger logger = Logger.getLogger(SelectionSortDemo.class.getName());
    public static void main(String[] args) {
        // logger.info("Started main...");
        int[] arr = {42, 11, 7, 89, 23, 15};

        // SelectionSortBack obj = new SelectionSortBack(arr);
        // obj.sortArrayBack();

        SelectionSortFront obj1 = new SelectionSortFront(arr);
        obj1.sortArrayFront();

        // int[] arr1 = mypkg.Utils.genIntArray(1_00_000);
        // SelectionSortBack obj2 = new SelectionSortBack(arr1);

        // long startTime = System.nanoTime();
        // obj2.sortArrayBack();
        // long endTime = System.nanoTime();

        System.out.print("Sorted Array is: " + mypkg.Utils.returnArray(arr));
        // System.out.print("Sorted Array is: " + mypkg.Utils.returnArray(arr1));

        // myutils.MyUtils.printArray(arr);
        // logger.info("Completed main.");
        // System.out.println("\nExecuted time in ms: " + (endTime - startTime)/1_000_000);
    }
}
