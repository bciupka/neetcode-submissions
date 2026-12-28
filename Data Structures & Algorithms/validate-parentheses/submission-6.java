class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '{' || c == '[' || c == '(') {
                stack.push(c);
                continue;
            }

            if (stack.isEmpty()) return false;
            
            char opening = stack.pop();
            int diff = c - opening;
            if (diff != 1 && diff != 2) {
                return false;
            }
        }

        return stack.isEmpty();
    }
}
