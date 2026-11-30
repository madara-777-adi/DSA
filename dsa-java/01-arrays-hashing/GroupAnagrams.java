// Problem: Group Anagrams
// Pattern: Arrays & Hashing (signature as a key)
// Trigger: "group words that are anagrams" / "group by something they share"
// Time: O(n * k)  Space: O(n * k)   (n = number of words, k = longest word)

import java.util.*;

public class GroupAnagrams {

    static List<List<String>> solve(String[] words) {
        // signature -> the group of words that share it
        Map<String, List<String>> groups = new HashMap<>();

        for (String word : words) {
            // 1. Build the word's signature: how many times each letter appears
            int[] count = new int[26];
            for (char ch : word.toCharArray()) {
                count[ch - 'a']++;
            }

            // 2. Turn it into a String, because arrays can't be used as map keys
            String key = Arrays.toString(count);

            // 3. Find this signature's group (or make a new one) and add the word
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }

        // The groups are the answer
        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        System.out.println(solve(new String[] { "eat", "tea", "tan", "ate", "nat", "bat" }));
        // [[eat, tea, ate], [tan, nat], [bat]] (group order may differ)

        System.out.println(solve(new String[] { "" })); // [[]] one group holding the empty word
        System.out.println(solve(new String[] { "a" })); // [[a]]
        System.out.println(solve(new String[] { "ab", "ba", "abc" })); // [[ab, ba], [abc]]
    }
}