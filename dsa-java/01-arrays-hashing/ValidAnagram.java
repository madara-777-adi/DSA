// Problem: Valid Anagram
// Pattern: Arrays & Hashing (frequency counting)
// Trigger: "same letters, same counts, any order" / "compare character frequencies"
// Time: O(n)  Space: O(1) (fixed 26 slots)


public class ValidAnagram {
    static boolean solve(String s, String t) {
        if (s.length() != t.length())
            return false;
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for (int c : count) {
            if (c != 0)
                return false;
        }
        return true;
    }
    
    public static void main(String[] args) {
        System.out.println(solve("anagram", "nagaram")); // true
        System.out.println(solve("rat", "car")); // false
        System.out.println(solve("aab", "abb")); // false
        System.out.println(solve("ab", "abc")); // false
        System.out.println(solve("", "")); // true
    }
}