// Problem: Contains Duplicate
// Pattern: Arrays & Hashing (seen-before lookup)
// Trigger: "have I seen this value before?" / "any duplicates?"
// Time: O(n)  Space: O(n)

// so my attempt was to record whether the item was in the list or not, 
// which mostly takes lesser lookup time than the whole array

import java.util.*;

public class ContainsDuplicate {
    static boolean solve(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (seen.contains(num)) {
                return true;
            }
            seen.add(num);

            // we can use either of these above or bottom means to perform the operation

            // if (!seen.add(num)) {
            // return true;
            // }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(solve(new int[] { 1, 2, 3, 1 })); // true
        System.out.println(solve(new int[] { 1, 2, 3, 4 })); // false
        System.out.println(solve(new int[] { 3, 3 })); // true
        System.out.println(solve(new int[] {})); // false
        System.out.println(solve(new int[] { -5, 0, -5 })); // true
    }
}