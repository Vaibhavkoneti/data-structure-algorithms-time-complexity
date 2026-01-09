import java.util.HashMap;
import java.util.HashSet;

public class Complexity_O_n {

    
    public static void wordFrequency(String text) {
        String[] words = text.split(" ");
        HashMap<String, Integer> freq = new HashMap<>();
        for (String word : words) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }

        System.out.println("Word Frequencies:");
        for (String word : freq.keySet()) {
            System.out.println(word + ": " + freq.get(word));
        }
        System.out.println();
    }

    
    public static void findMax(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        System.out.println("Maximum Value: " + max);
        System.out.println();
    }

    
    public static void checkDuplicates(int[] arr) {
        HashSet<Integer> seen = new HashSet<>();
        boolean hasDuplicate = false;
        for (int num : arr) {
            if (seen.contains(num)) {
                hasDuplicate = true;
                break;
            }
            seen.add(num);
        }
        System.out.println("Contains Duplicates: " + hasDuplicate);
        System.out.println();
    }

    public static void main(String[] args) {
        
        String text = "apple banana apple orange banana apple";
        wordFrequency(text);

        
        int[] numbers = {5, 3, 9, 2, 10, 6};
        findMax(numbers);

        
        int[] numsWithDup = {1, 2, 3, 4, 2};
        checkDuplicates(numsWithDup);
    }
}
