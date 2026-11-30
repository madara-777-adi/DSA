# Problems & Solutions

A record of every DSA problem I solve: the problem, how I thought about it, the final solution, and what to remember. Read this before interviews and before reattempting a problem.

**How to use this file before reattempting:** read only the *Problem* and *Trigger* of an entry, close the file, and try to solve it from scratch. Open the rest only to check yourself.

## Index

| # | Problem | Pattern | Time | Space | Status |
|---|---------|---------|------|-------|--------|
| 1 | [Contains Duplicate](#1-contains-duplicate) | Arrays & Hashing | O(n) | O(n) | Solved |
| 2 | [Valid Anagram](#2-valid-anagram) | Arrays & Hashing | O(n) | O(1) | Solved |

---

## 1. Contains Duplicate

**Pattern:** Arrays & Hashing  
**File:** `01-arrays-hashing/ContainsDuplicate.java`

### Problem
Given an integer array `nums`, return `true` if any value appears at least twice, `false` if every element is distinct.

```
[1, 2, 3, 1] -> true
[1, 2, 3, 4] -> false
[3, 3]       -> true
[]           -> false
```

### Trigger (how to recognize it)
"Any duplicates?" / "Have I seen this value before?"

### Thinking process
1. The question is really: *"Is this number already in my collection?"* That is a lookup, not a search.
2. **Brute force:** compare every pair with two nested loops. O(n²) time, O(1) space. Too slow for large inputs.
3. **Bottleneck:** for every element we rescan the rest of the array just to answer "seen it?".
4. **Fix:** use a structure with O(1) lookup, so one pass is enough. Record each element as we go, and stop the moment we see one that is already recorded.
5. **Why a `HashSet` and not a `HashMap`:** we only need existence, not counts. The first repeat ends the search, so counting adds nothing.
6. **Why not an array of counts:** values can be negative or up to 10⁹, so an array indexed by value is not possible. An array only works when the value range is small and known.

### Solution
```java
static boolean solve(int[] nums) {
    Set<Integer> seen = new HashSet<>();
    for (int num : nums) {
        if (!seen.add(num)) {   // add() returns false if it was already present
            return true;
        }
    }
    return false;
}
```

### Complexity
- **Time:** O(n). One pass, and `add` on a HashSet is O(1) on average.
- **Space:** O(n) in the worst case (all distinct).

### Remember
- `HashSet.add()` returns a `boolean`: `true` if newly added, `false` if already there. `if (!set.add(x))` does the check and the insert in a single hash operation.
- Edge cases: empty array and single-element array are both `false`.
- Alternative: sort first, then compare neighbours. O(n log n) time, but less extra space.
- **Always ask about the value constraints** before choosing array vs hash structure.

---

## 2. Valid Anagram

**Pattern:** Arrays & Hashing (frequency counting)  
**File:** `01-arrays-hashing/ValidAnagram.java`

### Problem
Given two strings `s` and `t`, return `true` if `t` is an anagram of `s` (same letters, same counts, any order).

```
"anagram", "nagaram" -> true
"rat", "car"         -> false
"aab", "abb"         -> false   (same letters, different counts)
"ab", "abc"          -> false   (different lengths)
```

**Constraint:** only lowercase `a` to `z`.

### Trigger
"Same characters, any order" / "compare character frequencies".

### Thinking process
1. Order does not matter. Only which letters and how many of each. Each string reduces to a frequency "fingerprint", and two strings are anagrams when the fingerprints match.
2. **Quick check first:** different lengths means `false` immediately.
3. **Approach A, sort both and compare:** O(n log n). Simple but slower.
4. **Approach B, count letters:** O(n).
5. **Mistake to avoid: a `HashSet` with removal.** A set remembers only *whether* a letter exists, not *how many times*. For `"aab"` vs `"abb"` it wrongly returns `true`, because the set holds one `a` and one `b` for both. Anagrams need **counts**, so the structure must store counts.
6. **Use one counting structure for both strings:** `++` for each letter of `s`, `--` for each letter of `t`. If they are anagrams, every count ends at exactly `0`. This works in a single loop because the length check guarantees index `i` is valid in both strings.
7. **Array vs HashMap:** the constraint says only `a` to `z`, so `int[26]` is faster and uses O(1) space. A HashMap is needed only when the character set is unknown.

### Solution
```java
static boolean solve(String s, String t) {
    if (s.length() != t.length()) return false;

    int[] count = new int[26];

    for (int i = 0; i < s.length(); i++) {
        count[s.charAt(i) - 'a']++;   // letter from s goes up
        count[t.charAt(i) - 'a']--;   // letter from t goes down
    }

    for (int c : count) {
        if (c != 0) return false;     // leftover means counts differ
    }
    return true;
}
```

### HashMap version (when the character set is unknown)
```java
Map<Character, Integer> count = new HashMap<>();
for (int i = 0; i < s.length(); i++) {
    count.merge(s.charAt(i), 1, Integer::sum);
    count.merge(t.charAt(i), -1, Integer::sum);
}
for (int v : count.values()) {
    if (v != 0) return false;
}
return true;
```

### Complexity
- **Time:** O(n).
- **Space:** O(1) for `int[26]` (fixed size). O(k) for the HashMap, where k is the number of distinct characters.

### Remember
- **Index trick:** `ch - 'a'` maps `'a'..'z'` to `0..25`. A `char` is a number (ASCII): `'a'` is 97, `'z'` is 122, `'A'` is 65, `'0'` is 48.
- **Choosing the structure from the input:**

| Input | Array | Index |
|---|---|---|
| lowercase `a` to `z` only | `int[26]` | `ch - 'a'` |
| any ASCII character | `int[128]` | `ch` |
| Unicode / unknown | `HashMap<Character, Integer>` | the char itself |

- **Uppercase and lowercase as different letters (52 distinct):** `ch - 'A'` alone does not give contiguous indices, because 6 punctuation characters (`[ \ ] ^ _ `` ` ``) sit between `'Z'` (90) and `'a'` (97). `'z' - 'A'` is 57. Either use `new int[58]` with `ch - 'A'`, use `int[128]` with `count[ch]`, or map each range with a helper. **Trace the first and last character of each range before trusting an index formula.**
- `toLowerCase()` changes the answer (`"Listen"` vs `"Silent"` would match). Only use it if the problem says case does not matter, so ask in an interview: *"Is it case-sensitive?"*
- Interview follow-up: "What if the strings contain Unicode?" Answer: switch to a HashMap.

---

## Pattern Notes

### Arrays & Hashing
- **Trigger:** "any duplicates?", "have I seen this before?", "count occurrences", "same elements".
- **Core idea:** one pass, remember what you have seen. Use a `HashSet` for existence, a `HashMap` or an array for counts.
- **Choose:** small, known value range means an array. Otherwise a hash structure.
- **Counting trick:** `++` for one input, `--` for the other. Match means all zeros.

---

## Template for new entries

```markdown
## N. Problem Name

**Pattern:**  
**File:** `folder/FileName.java`

### Problem
(statement + 2 to 3 examples + constraints)

### Trigger
(words in the problem that point to this pattern)

### Thinking process
1. Brute force and its cost
2. The bottleneck
3. The idea that removes the bottleneck
4. Mistakes or wrong turns I made

### Solution
(code)

### Complexity
- Time:
- Space:

### Remember
- Edge cases
- Gotchas
- Interview follow-ups
```