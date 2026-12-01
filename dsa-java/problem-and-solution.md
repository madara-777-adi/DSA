# Problems & Solutions

My notes on every DSA problem I solve. Read this before interviews and before trying a problem again.

**Tip:** Before retrying a problem, read only the _Problem_ and _Spot it_ lines, close the file, and try to solve it on your own. Open the rest only to check yourself.

## List of problems

| #   | Problem            | Idea in one line                                       |
| --- | ------------------ | ------------------------------------------------------ |
| 1   | Contains Duplicate | Remember what you've seen; shout if it repeats         |
| 2   | Valid Anagram      | Count the letters of both words; counts must match     |
| 3   | Two Sum            | For each number, check if its partner was already seen |

---

## 1. Contains Duplicate

**Problem:** Given a list of numbers, say whether any number appears more than once.

```
[1, 2, 3, 1] -> true
[1, 2, 3, 4] -> false
```

**Spot it:** The question is "have I seen this before?"

**How I thought about it**

- The slow way: compare every number with every other number. Too much work for big lists.
- The better way: walk through the list once and keep a "seen" box. For each number, if it's already in the box, we found a duplicate. If not, put it in the box.
- A set is the right box here, because we only care if a number is there, not how many times.

**Solution**

```java
static boolean solve(int[] nums) {
    Set<Integer> seen = new HashSet<>();
    for (int num : nums) {
        if (!seen.add(num)) {   // add() says "false" if it was already there
            return true;
        }
    }
    return false;
}
```

**Remember**

- Empty list or one number: no duplicates, so `false`.
- Speed: one pass, so it grows in step with the list size. Uses extra memory for the box.

---

## 2. Valid Anagram

**Problem:** Say whether two words use exactly the same letters the same number of times (order doesn't matter).

```
"anagram", "nagaram" -> true
"rat", "car"         -> false
```

**Spot it:** "Same letters, any order."

**How I thought about it**

- If the two words have different lengths, the answer is no. Stop right there.
- Order doesn't matter, only how many of each letter. So count the letters.
- Use one counter for both words: add 1 for each letter of the first word, subtract 1 for each letter of the second. If they're anagrams, everything cancels out to zero.
- Wrong turn I took: using a set. A set only remembers that a letter exists, not how many times. "aab" and "abb" would wrongly look the same.
- With only a to z, a simple 26-slot array is enough. `letter - 'a'` turns a letter into a slot number (a = 0, b = 1, ... z = 25).

**Solution**

```java
static boolean solve(String s, String t) {
    if (s.length() != t.length()) return false;

    int[] count = new int[26];
    for (int i = 0; i < s.length(); i++) {
        count[s.charAt(i) - 'a']++;
        count[t.charAt(i) - 'a']--;
    }
    for (int c : count) {
        if (c != 0) return false;
    }
    return true;
}
```

**Remember**

- Which counter to use depends on the letters allowed:
  - only a to z: 26 slots
  - any normal keyboard character: 128 slots (use the character itself as the slot)
  - anything else (like emojis): use a HashMap
- Capital and small letters are not next to each other in the character table, so `'z' - 'A'` is 57, not 51. Check the first and last letter of each range before trusting a formula like this.
- Ask in an interview: "Do capital and small letters count as different?"

---

## 3. Two Sum

**Problem:** Given a list of numbers and a target, return the positions (not the values) of the two numbers that add up to the target. Exactly one answer exists, and you can't use the same number twice.

```
[2, 7, 11, 15], target 9 -> [0, 1]
[3, 2, 4],      target 6 -> [1, 2]
[3, 3],         target 6 -> [0, 1]
```

**Spot it:** "Find two numbers that add up to something."

**How I thought about it**

- The slow way: try every pair of numbers. Too much work for big lists.
- Key idea: if I'm holding a number, there is only one partner that works: `target - number`. So instead of searching for a partner, just ask "have I already seen it?"
- So keep a box of numbers I've passed, and next to each number, remember its position. We need the position because that's what the answer asks for.
- For each number: first check if its partner is in the box. If yes, we're done. If not, put this number in the box.
- Check first, add after. That way a number can never pair with itself.
- Wrong turn I took: I only checked the number right next to the current one. The partner can be anywhere in the list, not just beside it.

**Solution**

```java
static int[] solve(int[] nums, int target) {
    Map<Integer, Integer> seen = new HashMap<>();   // number -> its position

    for (int i = 0; i < nums.length; i++) {
        int need = target - nums[i];

        if (seen.containsKey(need)) {
            return new int[]{ seen.get(need), i };  // partner's position, my position
        }
        seen.put(nums[i], i);
    }
    return new int[]{};
}
```

**Remember**

- The box holds numbers I've already passed, never sums.
- Answer = the partner's old position (from the box) plus my current position.
- Test case that catches mistakes: `[2, 11, 7, 15]`, target 9. The answer is `[0, 2]`, and the two numbers are not neighbors.

---

## Pattern notes

### Remember what you've seen (Arrays & Hashing)

- **Spot it:** duplicates, "seen before?", counting, matching pairs.
- **Idea:** walk through once, keep a box of what you've seen. A set if you only need "is it there?", a map if you need a count or a position.
- **Which box:** if the possible values are few and known (like a to z), a plain array is fastest. Otherwise use a set or map.

---

## 4. Group Anagrams

**Problem:** Given a list of words, put words that are anagrams of each other into the same group. Groups and the words inside them can be in any order.

```
["eat", "tea", "tan", "ate", "nat", "bat"]
-> [["eat","tea","ate"], ["tan","nat"], ["bat"]]
```

**Spot it:** "Group things that share something." Here, what they share is the same letters.

**How I thought about it**

- The slow way: take each word and compare it with every group made so far. Far too much comparing.
- The better way: give every word a "signature" that is the same for all its anagrams. Then each word can go straight into the bucket named by its signature. No comparing at all.
- Two ways to make a signature:
  - Sort the letters: "eat" and "tea" both become "aet". Easy to write, works for any characters.
  - Count the letters (how many a's, b's, ... z's). Faster for long words, but only works when the letters are a to z.
- The buckets are kept in a map: signature -> list of words.
- My first idea was to keep one word and compare the rest with it. It works, but it is the slow way. The signature does the same job without comparing.
- Java catch: an array can't be used as a map key (Java checks where it sits in memory, not what it holds). Turn the counts into a String first.
  **Solution**

```java
static List<List<String>> solve(String[] words) {
    Map<String, List<String>> groups = new HashMap<>();   // signature -> words

    for (String word : words) {
        int[] count = new int[26];
        for (char ch : word.toCharArray()) {
            count[ch - 'a']++;
        }
        String key = Arrays.toString(count);              // the signature

        groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
    }
    return new ArrayList<>(groups.values());
}
```

**Remember**

- `computeIfAbsent` means: if this signature has no bucket yet, make an empty one, then add the word.
- Sorting version: only the signature step changes (sort the letters and use them as the key). Shorter to write, a little slower.
- In an interview: write the sorting version first, then say the counting version is faster for long words. Both are fine.
- Can't do better than reading every letter once, so counting is as fast as this problem gets.
- Empty word: it forms its own group, so `[""]` gives `[[""]]`.
- Order of groups in the answer can differ from the example. That's allowed.

---

## Pattern notes

### Remember what you've seen (Arrays & Hashing)

- **Spot it:** duplicates, "seen before?", counting, matching pairs.
- **Idea:** walk through once, keep a box of what you've seen. A set if you only need "is it there?", a map if you need a count or a position.
- **Signature trick:** to group things that are "the same in some way", compute a signature that matches for all of them and use it as the map key.
- **Which box:** if the possible values are few and known (like a to z), a plain array is fastest. Otherwise use a set or map.

## 5. Longest Consecutive Sequence

**Problem:** Given an unsorted list of numbers, return the length of the longest run of consecutive values (like 4, 5, 6, 7). Must run in O(n).

```
[100, 4, 200, 1, 3, 2]         -> 4
[0, 3, 7, 2, 5, 8, 4, 6, 0, 1] -> 9
[1, 0, 1, 2]                   -> 3
```

**Spot it:** "Longest run of consecutive values" and "must be O(n)", which rules out sorting.

**How I thought about it**

- The slow way: from every number, keep asking "is the next number there?". With a set the questions are fast, but walking from every number repeats the same walks (15 steps for 1 to 5). Too slow.
- The better way: only walk from the **start** of a run. A number is a start if the number just below it is missing. Numbers in the middle are skipped.
- Every number gets walked over only once, by the start of its own run, so the total work is O(n).
- Wrong turns I took:
  - Looking at the next array element. Consecutive values are not next to each other in the array. Look them up by value in a set.
  - Trying to do it in one pass. When 1 is read, 2 may not be in the set yet. Fill the set first, then compare.
  - Thinking "x-1 is there, so add it". The x-1 check is only a question to decide whether to walk. It never adds to the count.
- A set is enough, since we only ask "is it there?". No counts or positions needed.

**Solution**

```java
static int solve(int[] nums) {
    Set<Integer> set = new HashSet<>();
    for (int x : nums) set.add(x);

    int best = 0;
    for (int x : set) {
        if (!set.contains(x - 1)) {
            int cur = x, length = 1;
            while (set.contains(cur + 1)) { cur++; length++; }
            best = Math.max(best, length);
        }
    }
    return best;
}
```

**Remember**

- Loop over the **set**, not the array. With duplicate starts, an array loop can walk the same chain many times and become O(n²).
- Empty array returns 0.
- Duplicates count once: `[1, 0, 1, 2]` is 3, not 4.
- Sorting works but costs O(n log n), so it is not allowed here.
- In an interview: say the slow way first, then "only start from a number with no x-1".

---

## Template for new problems

```markdown
## N. Problem Name

**Problem:** (one or two lines + examples)

**Spot it:** (words that point to this approach)

**How I thought about it**

- The slow way
- The better way
- Wrong turns I took

**Solution**
(code)

**Remember**

- Edge cases, tricks, things to ask in an interview
```
