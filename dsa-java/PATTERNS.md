## Arrays & Hashing
- Trigger: "any duplicates?", "have I seen this before?", "count occurrences"
- Idea: one pass, remember what you've seen in a HashSet (existence) or HashMap/array (counts)
- Choose: small known range of values -> array; otherwise -> hash structure
- Problems: ContainsDuplicate

- Counting variant: if the problem is about frequencies, use int[26] (a-z) or int[128] (ASCII); use a HashMap only if the character set is unknown
- Trick: ++ for one input, -- for the other; anagram if every slot ends at 0
- Index trick: ch - 'a' maps 'a'..'z' to 0..25
- Problems: ContainsDuplicate, ValidAnagram