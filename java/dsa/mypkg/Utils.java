package mypkg;
import java.util.Random;

/**
 * My Utilities
 * Utils
 * 
 * <p>
 * Revision History:
 * <ul>
 *   <li>1.1.0 - getIntArray(): Added support for specifying maximum value.</li>
 * </ul>
 * 
 * @author Sujay
 * @since 1.0
 * @version 1.1
 * 
 * 
 */
public class Utils {

    /**
     * Generates an array of random n integers.
     * 
     * @param n Number of integers to generate
     * @param maxVal Generates integers from 0 to maxVal 
     * @return Array of Integers
     */
    public static int[] genIntArray(int n, int maxVal) {
        int arr[] = new int[n];
        

        Random rand = new Random();

        for (int i = 0; i < n; i++) {
            // arr[i] = rand.nextInt(Integer.MAX_VALUE);
            arr[i] = rand.nextInt(maxVal);
        }

        return arr;

    }

    public static String returnArray(int[] arr) {
        String s = "{";
        for (int i = 0; i < arr.length; i++) {
            if (i < arr.length-1){
                s += arr[i] + ", ";
            }
            else {
                s += arr[i] + "} ";
            }
        }
        // s += "\n";
        return s;
    }

    public static void  printArray(int[] arr) {
        System.out.print("{");
        for (int i = 0; i < arr.length; i++) {
            if (i < arr.length-1){
                System.out.print(arr[i] + ", ");
            }
            else {
                System.out.println(arr[i] + "}");
            }
        }
    }

}

