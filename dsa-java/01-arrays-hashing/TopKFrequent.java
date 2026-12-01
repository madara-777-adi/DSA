// Problem: Top K Frequent Elements
// Pattern: Arrays & Hashing (count, then pick the top)
// Trigger: "k most frequent" / "top k by how often they appear"
// Time: O(n log n)  Space: O(n)   (sorting version)

import java.util.*;

public class TopKFrequent {

    static int[] solve(int[] nums, int k) {
        // Stage 1: count how often each number appears
        Map<Integer, Integer> count = new HashMap<>();
        for (int num : nums) {
            count.merge(num, 1, Integer::sum);
        }

        // Stage 2: sort the numbers by their count, biggest first
        List<Integer> numbers = new ArrayList<>(count.keySet());
        numbers.sort((a, b) -> count.get(b) - count.get(a));

        // Take the first k
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = numbers.get(i);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(solve(new int[]{1, 1, 1, 2, 2, 3}, 2))); // [1, 2]
        System.out.println(Arrays.toString(solve(new int[]{1}, 1)));                 // [1]
        System.out.println(Arrays.toString(solve(new int[]{4, 4, 5, 5, 6}, 2)));     // [4, 5] or [5, 4]
        System.out.println(Arrays.toString(solve(new int[]{3, 3, 3, 1, 2, 2}, 2)));  // [3, 2]
    }
}