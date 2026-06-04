public import java.util.Arrays;

public class NationalVehicleRegistryRadixSort {

    // Function to get maximum value
    static int getMax(int[] arr) {
        int max = arr[0];

        for (int num : arr) {
            if (num > max)
                max = num;
        }

        return max;
    }

    // Stable Counting Sort based on digit represented by exp
    static void countingSort(int[] arr, int exp) {

        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        // Count occurrences of digits
        for (int i = 0; i < n; i++) {
            int digit = (arr[i] / exp) % 10;
            count[digit]++;
        }

        // Convert count[] to cumulative count[]
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Build output array (right-to-left for stability)
        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        // Copy output back to arr
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }

        System.out.println("After digit place " + exp + ": "
                + Arrays.toString(arr));
    }

    // LSD Radix Sort
    static void radixSort(int[] arr) {

        int max = getMax(arr);

        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSort(arr, exp);
        }
    }

    public static void main(String[] args) {

        int[] registrationIDs = {
                582, 143, 761, 298,
                435, 814, 627, 350
        };

        System.out.println("Original Array:");
        System.out.println(Arrays.toString(registrationIDs));

        radixSort(registrationIDs);

        System.out.println("\nFinal Sorted Array:");
        System.out.println(Arrays.toString(registrationIDs));
    }
} {
    
}
