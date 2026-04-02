package stacks;

import java.util.Stack;

public class ValidParentheses {

    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (c == ')' && top != '(') return false;
                if (c == ']' && top != '[') return false;
                if (c == '}' && top != '{') return false;
            }
        }
        return stack.isEmpty();
    }

    public static int minInsertionsToValid(String s) {
        int openNeeded = 0;
        int insertions = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                openNeeded++;
            } else {
                if (openNeeded > 0) {
                    openNeeded--;
                } else {
                    insertions++;
                }
            }
        }
        return insertions + openNeeded;
    }

    public static void main(String[] args) {
        // Test 1: Valid parentheses
        System.out.println("Test 1: " + isValid("()") + " (expected true)");
        System.out.println("Test 2: " + isValid("()[]{}") + " (expected true)");
        System.out.println("Test 3: " + isValid("{[()]}") + " (expected true)");

        // Test 2: Invalid parentheses
        System.out.println("Test 4: " + isValid("(]") + " (expected false)");
        System.out.println("Test 5: " + isValid("([)]") + " (expected false)");
        System.out.println("Test 6: " + isValid("(") + " (expected false)");
        System.out.println("Test 7: " + isValid(")") + " (expected false)");

        // Test 3: Edge cases
        System.out.println("Test 8: " + isValid("") + " (expected true)");
        System.out.println("Test 9: " + isValid("((()))") + " (expected true)");

        // Test 4: Minimum insertions
        System.out.println("Insertions '()':   " + minInsertionsToValid("()") + " (expected 0)");
        System.out.println("Insertions '(()':   " + minInsertionsToValid("(()") + " (expected 1)");
        System.out.println("Insertions '))((':  " + minInsertionsToValid("))((") + " (expected 4)");
    }
}
