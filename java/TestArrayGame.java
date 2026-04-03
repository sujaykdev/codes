class ArrayGame {
    private int[] arr;

    ArrayGame(int[] arr) {
        int alen = arr.length;
        this.arr = new int[alen];
    }

    void display() {
        System.out.printf("%n[ ");
        for (int i = 0; i < this.arr.length; i++) {
            System.out.printf("%d", this.arr[i]);
            if (i < arr.length - 1) System.out.print(", ");   
        }
        System.out.println(" ]");
    }

    public void reverseArray() {
        int left = 0;
        int right = this.arr.length - 1;
       
        while (left < right) {
            int temp = this.arr[left];
            this.arr[left] = this.arr[right];
            this.arr[right] = temp;
            System.out.println("Swapped " + this.arr[left] + " and " + this.arr[right]);
            this.display();
            left++;
            right--;
        }
    }

    public int sumOfIndices(int ind) {
        int sum = 0;
       
        if (ind == 0) {
            for (int i = 0; i < this.arr.length; i += 2) {
                sum += this.arr[i];
            }
            return sum;
        }
        else if (ind == 1) {
            for (int i = 1; i < this.arr.length; i += 2) {
                sum += this.arr[i];
            }
            return sum;
        }
        return 0;
    }

	void leftRotate(int p) {
        int len = arr.length;           
        int[] temp = new int[p];
       
        for (int i = 0; i < p; i++) {
            temp[i] = arr[i];
        }
       
        for (int i = 0; i < len - p; i++) {
            arr[i] = arr[i + p];
        }
       
        for (int i = 0; i < p; i++) {
            arr[len - p + i] = temp[i];
        }
        this.display();
    }
   
	void rightRotate(int p) {
        int len = arr.length;           
        int[] temp = new int[p];
       
        for (int i = 0; i < p; i++) {
            temp[i] = arr[len - p + i];
        }
       
        for (int i = len - 1; i >= p; i--) {
            arr[i] = arr[i - p];
        }
       
        for (int i = 0; i < p; i++) {
            arr[i] = temp[i];
        }
        this.display();
    }
}

public class TestArrayGame {
    public static void main(String[] args) {
       
        int[] numbers = {10, 25, 30, 45, 50, 65, 70};
        ArrayGame ag1 = new ArrayGame(numbers);
        
        System.out.println("=== ARRAY ROTATION GAME ===");
        System.out.print("Original Array:");
        ag1.display();
        
        System.out.print("Reversed Array: ");
        ag1.reverseArray();
       
        int evenSum = ag1.sumOfIndices(0);
        System.out.println("Sum of elements at even indices: " + evenSum);
        
        int oddSum = ag1.sumOfIndices(1);           
        System.out.println("Sum of elements at odd indices: " + oddSum);

        System.out.print("Rotating Array left by 2:");
        ag1.leftRotate(2);
        System.out.print("Rotating Array rigth by 2:");
        ag1.rightRotate(2);
       
        System.out.println("\n=== Game Completed ===");
    }
}