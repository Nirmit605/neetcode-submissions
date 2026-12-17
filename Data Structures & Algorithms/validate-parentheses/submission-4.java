class Solution {
    boolean is_match(char a, char b) {
        return (a == '(' && b == ')') || (a == '[' && b == ']') || (a == '{' && b == '}');
    }

    public boolean isValid(String s) {
        int len = s.length();
        int top = -1;
        char[] arr = s.toCharArray();
        char[] tester = new char[len];

        for (int i = 0; i < len; i++) {
            char c = arr[i];
            if (c == '(' || c == '[' || c == '{') {
                tester[++top] = c;
            } else {
                // If stack is empty OR top opening bracket doesn't match, fail immediately
                if (top == -1 || !is_match(tester[top], c)) {
                    return false;
                }
                top--;
            }
        }

        return top == -1;
    }
}