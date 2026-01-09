import java.util.Arrays;

public class Complexity_O_n_factorial {

    // Method to swap two elements in an array
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Recursive method to generate all permutations
    public static void generatePermutations(int[] arr, int index) {
        if (index == arr.length) {
            System.out.println(Arrays.toString(arr));
            return;
        }

        for (int i = index; i < arr.length; i++) {
            swap(arr, index, i);
            generatePermutations(arr, index + 1);
            swap(arr, index, i); // backtrack
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};

        System.out.println("All permutations of the array:");
        generatePermutations(arr, 0);
    }
}
