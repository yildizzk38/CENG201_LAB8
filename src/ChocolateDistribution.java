import java.util.Arrays;
import java.util.Scanner;

public class ChocolateDistribution {

    // TODO 1: Implement Merge Sort.
    public static void mergeSort(int[] arr, int left, int right) {

        // Step 1: Check whether the subarray has more than one element.
        if (left < right) {

            // Step 2: Find the middle index.
            int mid = left + (right - left) / 2;

            // Step 3: Recursively sort the left half.
            mergeSort(arr, left, mid);

            // Step 4: Recursively sort the right half.
            mergeSort(arr, mid + 1, right);

            // Step 5: Merge the two sorted halves.
            merge(arr, left, mid, right);
        }
    }

    // TODO 2: Merge two sorted subarrays.
    public static void merge(int[] arr, int left, int mid, int right) {

        // Step 1: Create temporary arrays for the left and right halves.
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];

        // Step 2: Copy the elements into the temporary arrays.
        for (int i = 0; i < n1; i++) {
            leftArray[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArray[j] = arr[mid + 1 + j];
        }

        // Step 3: Initialize index variables for both arrays
        // and the original array.
        int i = 0, j = 0;
        int k = left;

        // Step 4: Compare elements and copy the smaller one
        // into the original array.
        while (i < n1 && j < n2) {
            if (leftArray[i] <= rightArray[j]) {
                arr[k] = leftArray[i];
                i++;
            } else {
                arr[k] = rightArray[j];
                j++;
            }
            k++;
        }

        // Step 5: Copy any remaining elements.
        while (i < n1) {
            arr[k] = leftArray[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = rightArray[j];
            j++;
            k++;
        }
    }

    // TODO 3: Find the minimum difference.
    public static int[] findMinDifference(int[] arr, int m) {

        int n = arr.length;

        // Step 1: Check whether the number of students is valid.
        // If m <= 0 or m > n, return null.
        if (m <= 0 || m > n) {
            return null;
        }

        // Step 2: Sort the array using the mergeSort() method.
        mergeSort(arr, 0, n - 1);

        // Step 3: Initialize the minimum difference.
        // Use Integer.MAX_VALUE.
        int minDifference = Integer.MAX_VALUE;

        // Step 4: Create a variable to store the starting index
        // of the group that has the minimum difference.
        // Initialize it to 0.
        int startIndex = 0;

        // Step 5: Examine every consecutive group of m packets.
        // Use a for loop from i = 0 to i <= n - m.
        for (int i = 0; i <= n - m; i++) {

            // Step 6: Calculate the difference between the
            // last and first elements of the current group.
            int diff = arr[i + m - 1] - arr[i];

            // Step 7: If the calculated difference is smaller
            // than the current minimum difference:
            // - Update minDifference.
            // - Update the starting index of the selected group.
            if (diff < minDifference) {
                minDifference = diff;
                startIndex = i;
            }
        }

        // Step 8: Create a new integer array of size m
        // to store the selected packets.
        int[] selectedPackets = new int[m];

        // Step 9: Copy the selected m packets from the sorted
        // array into the new array.
        for (int i = 0; i < m; i++) {
            selectedPackets[i] = arr[startIndex + i];
        }

        // Step 10: Return the array containing the selected packets.
        return selectedPackets;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read total number of packets.
        System.out.print("Enter total number of chocolate packets: ");
        int n = scanner.nextInt();

        // Read chocolate quantities into an array.
        int[] packets = new int[n];
        System.out.println("Enter the chocolates in each packet:");
        for (int i = 0; i < n; i++) {
            packets[i] = scanner.nextInt();
        }

        // Read number of students.
        System.out.print("Enter number of students: ");
        int m = scanner.nextInt();

        // Find the optimal packets with minimum difference.
        int[] result = findMinDifference(packets, m);

        if (result != null) {
            int minDiff = result[m - 1] - result[0];
            System.out.println("Selected packets: " + Arrays.toString(result));
            System.out.println("Minimum difference: " + minDiff);
        } else {
            System.out.println("Invalid number of students.");
        }

        scanner.close();
    }
}

/*
 * =========================================================================
 * QUESTIONS & ANSWERS
 * =========================================================================
 *
 * Operation                       Time Complexity
 * -------------------------------------------------------------------------
 * Merge Sort                      O(n log n)
 * Examining consecutive groups    O(n)
 *
 * 1. Why is Merge Sort O(n log n)?
 *    Merge Sort follows a divide-and-conquer approach. It recursively divides
 *    the array into two halves until subarrays of size 1 are reached, which
 *    creates log2(n) levels of recursion. At each level, merging all subarrays
 *    back together requires comparing and copying all n elements, taking O(n)
 *    time per level. Multiplying the number of levels by the work per level
 *    results in O(n log n) time complexity.
 *
 * 2. Why is examining the groups O(n)?
 *    Once the array is sorted, a single loop (sliding window of size m) runs
 *    from index 0 to n - m. In each iteration, calculating the difference
 *    between the last and first elements of the group (arr[i + m - 1] - arr[i])
 *    takes constant O(1) time. In the worst case (when m = 1), the loop runs
 *    n times, yielding linear O(n) time complexity.
 * =========================================================================
 */