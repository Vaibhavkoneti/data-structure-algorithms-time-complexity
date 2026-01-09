public class Complexity_O_log_n {

    // Method: Binary search in a sorted array
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid; // Target found
            } else if (arr[mid] < target) {
                left = mid + 1; // Search in right half
            } else {
                right = mid - 1; // Search in left half
            }
        }

        return -1; // Target not found
    }

    public static void main(String[] args) {
        // Input: Sorted array
        int[] sortedArray = {2, 4, 6, 8, 10, 12, 14, 16, 18, 20};

        // Target element to search
        int target = 12;

        // Perform binary search
        int index = binarySearch(sortedArray, target);

        // Output result
        if (index != -1) {
            System.out.println("Element " + target + " found at index " + index);
        } else {
            System.out.println("Element " + target + " not found in the array");
        }
    }
}
