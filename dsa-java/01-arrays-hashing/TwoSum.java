// Problem: Two Sum
// Pattern: Arrays & Hashing (complement lookup)
// Trigger: "find two elements that add up to a target", return indices
// Time: O(n)  Space: O(n)

import java.util.*;

public class TwoSum {

    static int[] solve(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>(); // number -> index

        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];

            if (seen.containsKey(need)) {
                return new int[] { seen.get(need), i };
            }
            seen.put(nums[i], i);
        }
        return new int[] {};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(solve(new int[] { 2, 7, 11, 15 }, 9))); // [0, 1]
        System.out.println(Arrays.toString(solve(new int[] { 3, 2, 4 }, 6))); // [1, 2]
        System.out.println(Arrays.toString(solve(new int[] { 3, 3 }, 6))); // [0, 1]
        System.out.println(Arrays.toString(solve(new int[] { 2, 11, 7, 15 }, 9))); // [0, 2]
    }
}