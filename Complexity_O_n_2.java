public class Complexity_O_n_2 {

    
    public static void printAllPairs(int[] arr) {
        System.out.println("All pairs:");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.print("(" + arr[i] + ", " + arr[j] + ") ");
            }
            System.out.println();
        }
        System.out.println();
    }

    
    public static int countPairsWithSum(int[] arr, int target) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    count++;
                }
            }
        }
        return count;
    }

    
    public static boolean hasDuplicatesBruteForce(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        
        int[] numbers = {1, 2, 3, 2};

       
        printAllPairs(numbers);

       
        int targetSum = 4;
        int pairCount = countPairsWithSum(numbers, targetSum);
        System.out.println("Number of pairs with sum " + targetSum + ": " + pairCount);
        System.out.println();

        
        boolean hasDup = hasDuplicatesBruteForce(numbers);
        System.out.println("Array contains duplicates: " + hasDup);
    }
}
