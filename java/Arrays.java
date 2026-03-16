public class Arrays {
    void intro() {
        int[] numbers = {1, 2, 3, 4, 5};
        String[] names = {"Geek1", "Geek2", "Geek3"};
        System.out.println("First number: " + numbers[0]);
        System.out.println("Second name: " + names[1]);
//		System.out.println("Array of number: " + numbers);
//      System.out.println("Array of name: " + names);
        System.out.println();
    }
    
    void createArr() {
        // Primitive array
        int[] arr1 = {10, 20, 30, 40};
        int n = arr1.length;

        System.out.print("Primitive Array -> ");
        for (int i = 0; i < n; i++)
            System.out.print(arr1[i] + " ");

        System.out.println();

        // Non-primitive array (String objects)
        String[] arr2 = {"Akhila", "Sujay", "Ruthu"};

        System.out.print("Non-Primitive Array -> ");
        for (int i = 0; i < arr2.length; i++)
            System.out.print(arr2[i] + " ");

        System.out.println();
        System.out.println();

    }

    void printArr() {
        // Arrays:
        int[] numbers = {1, 2, 3, 4, 5};  // Option A
        String[] names = {"Geek1", "Geek2", "Geek3"};
        System.out.println("First number: " + numbers[0]);
        System.out.println("Second name: " + names[1]);

        // Declare array with size
        int[] numbersArr = new int[5];  // 5 elements  uisng option B
        // Assign values later
        numbersArr[0] = 10;
        numbersArr[1] = 20;
        numbersArr[2] = 30;
        numbersArr[3] = 40;
        numbersArr[4] = 50;
        for(int i=0; i< numbersArr.length; i++) 
			System.out.printf("Array numbers[%d]: %d\n", i, numbersArr[i]); 
    }

    public static void main(String[] args) {
        Arrays obj = new Arrays();
		obj.intro();
        obj.createArr();
        obj.printArr();    
    }

}			
