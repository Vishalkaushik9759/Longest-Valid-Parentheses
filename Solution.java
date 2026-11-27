public class Solution {
    
    public static int longestValidParentheses(String s) {

        int open = 0;
        int close = 0;
        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                open++;
            } else {
                close++;
            }

            if (open == close) {
                maxLen = Math.max(maxLen, 2 * close);
            }
            else if (close > open) {
                open = 0;
                close = 0;
            }
        }

        open = 0;
        close = 0;

        
        for (int i = s.length() - 1; i >= 0; i--) {

            if (s.charAt(i) == '(') {
                open++;
            } else {
                close++;
            }

            if (open == close) {
                maxLen = Math.max(maxLen, 2 * open);
            }
            else if (open > close) {
                open = 0;
                close = 0;
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {

        System.out.println(longestValidParentheses("(()(((((()"));
        System.out.println(longestValidParentheses(")()())"));
        System.out.println(longestValidParentheses(""));
    }


}

