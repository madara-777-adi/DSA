class Solution {
    public int strStr(String haystack, String needle) {
        if (needle.isEmpty()) {
            return 0;
        }

        int h = haystack.length();
        int n = needle.length();

        for (int i = 0; i <= h - n; i++) {
            // Compare character by character
            boolean match = true;
            for (int j = 0; j < n; j++) {
                if (haystack.charAt(i + j) != needle.charAt(j)) {
                    match = false;
                    break; // Exit early on mismatch
                }
            }
            if (match) {
                return i;
            }
        }

        return -1;
    }
}





/////////////////////////////////////////
/// 
/// 
/// 
/// 
/// 
class Solution {
    public int strStr(String haystack, String needle) {
        if (needle.isEmpty()) {
            return 0;
        }

        // Build LPS (Longest Proper Prefix which is also Suffix)
        int[] lps = buildLPS(needle);
        
        int h = 0;  // haystack pointer
        int n = 0;  // needle pointer
        
        while (h < haystack.length()) {
            if (haystack.charAt(h) == needle.charAt(n)) {
                h++;
                n++;
            }
            
            // Entire needle matched
            if (n == needle.length()) {
                return h - n;
            }
            
            // Mismatch after some matches
            if (h < haystack.length() && haystack.charAt(h) != needle.charAt(n)) {
                if (n != 0) {
                    n = lps[n - 1];  // Use LPS to skip ahead
                } else {
                    h++;  // Move haystack pointer
                }
            }
        }
        
        return -1;
    }
    
    private int[] buildLPS(String needle) {
        int n = needle.length();
        int[] lps = new int[n];
        int len = 0;
        int i = 1;
        
        while (i < n) {
            if (needle.charAt(i) == needle.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        
        return lps;
    }
}