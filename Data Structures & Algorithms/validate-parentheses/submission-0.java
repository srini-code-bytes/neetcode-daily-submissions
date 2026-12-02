class Solution {
    public boolean isValid(String s) {
        // This stack stores opening brackets we have seen.
        // A stack works "last in, first out":
        // the most recently opened bracket must be closed first.
        Deque<Character> stack = new ArrayDeque<>();

        // Look at each character in the string, one at a time.
        for (char c : s.toCharArray()) {

            // If the character is an opening bracket,
            // save it in the stack.
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                // This character is a closing bracket.
                // If the stack is empty, there is no opening bracket
                // available to match it.
                if (stack.isEmpty()) {
                    return false;
                }

                // Remove the most recently added opening bracket.
                char open = stack.pop();

                // Check whether the opening and closing brackets match.
                //
                // ')' must match '('
                // '}' must match '{'
                // ']' must match '['
                if ((c == ')' && open != '(') ||
                    (c == '}' && open != '{') ||
                    (c == ']' && open != '[')) {

                    // The brackets do not match, so the string is invalid.
                    return false;
                }
            }
        }

        // If the stack is empty, every opening bracket was closed.
        // If it is not empty, some opening brackets were never closed.
        return stack.isEmpty();
    }
}