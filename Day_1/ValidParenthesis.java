// function isValidParenthesis(s) {
// Step 1: Create hashmap for complements
// Step 2: Create empty stack
// Step 3: Loop through each character
//   - if opening bracket → ???
//   - if closing bracket → ???
// Step 4: After loop → check stack
// Step 5: return ???
// }

import java.util.HashMap;

public class ValidParenthesis {
    public static boolean isValidParenthesis(String s) {
        // Hashmap: closing bracket → opening bracket
        HashMap<Character, Character> map = new HashMap<>();
        map.put(')', '(');
        map.put(']', '[');
        map.put('}', '{');

        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            // If c is a closing bracket
            if (map.containsKey(c)) {
                // Check: is stack empty? OR does top not match?
                if (stack.isEmpty() || stack.pop() != map.get(c)) {
                    return false;
                }
            } else {
                // c is an opening bracket → push it
                stack.push(c);
            }
        }

        // At the end, stack must be empty
        return stack.isEmpty();
    }
}