import java.util.ArrayList;

public class Complexity_O_2_n {

    // Method to generate all subsets of the array
    public static void generateSubsets(int[] arr, ArrayList<Integer> subset, int index) {
        if (index == arr.length) {
            System.out.println(subset);
            return;
        }

        // Include current element
        subset.add(arr[index]);
        generateSubsets(arr, subset, index + 1);

        // Exclude current element
        subset.remove(subset.size() - 1);
        generateSubsets(arr, subset, index + 1);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        ArrayList<Integer> subset = new ArrayList<>();

        System.out.println("All subsets of the array:");
        generateSubsets(arr, subset, 0);
    }
}
