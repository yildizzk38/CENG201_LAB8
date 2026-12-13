import java.util.Scanner;

public class QuickSelectKSmallLarge {

    // TODO 1: Partition the array around the pivot.
    public static int partition(int[] arr, int low, int high) {

        // Step 1: Select the last element as the pivot.
        int pivot = arr[high];

        // Step 2: Initialize the position for smaller elements.
        int i = low - 1;

        // Step 3: Traverse the array from low to high - 1.
        for (int j = low; j < high; j++) {

            // Step 4: If the current element is smaller than pivot,
            // move it to the left side.
            if (arr[j] < pivot) {

                i++;

                // Swap arr[i] and arr[j].
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Step 5: Place the pivot in its correct position.
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        // Step 6: Return the pivot's final index.
        return i + 1;
    }

    // TODO 2: Implement Quickselect.
    public static int quickSelect(int[] arr, int low,
                                  int high, int targetIndex) {

        // Step 1: Repeat while the search range is valid.
        while (low <= high) {

            // Step 2: Partition the array.
            int pivotIndex = partition(arr, low, high);

            // Step 3: Check whether the pivot is the target.
            if (pivotIndex == targetIndex) {
                return arr[pivotIndex];
            }

            // Step 4: If the target is on the left,
            // continue searching the left side.
            else if (targetIndex < pivotIndex) {
                high = pivotIndex - 1;
            }

            // Step 5: Otherwise, search the right side.
            else {
                low = pivotIndex + 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        System.out.print("Enter k: ");
        int k = input.nextInt();

        if (k < 1 || k > n) {
            System.out.println("Invalid value of k!");
        } else {

            // Convert k to zero-based target indexes.
            int smallestIndex = k - 1;
            int largestIndex = n - k;

            // Use separate copies for the two searches.
            int[] smallestArray = arr.clone();
            int[] largestArray = arr.clone();

            int kthSmallest = quickSelect(
                    smallestArray, 0, n - 1, smallestIndex
            );

            int kthLargest = quickSelect(
                    largestArray, 0, n - 1, largestIndex
            );

            System.out.println("\n--- Results ---");
            System.out.println(k + "th smallest element: " + kthSmallest);
            System.out.println(k + "th largest element: " + kthLargest);
        }

        input.close();
    }
}