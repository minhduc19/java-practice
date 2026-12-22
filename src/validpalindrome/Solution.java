package validpalindrome;

import java.util.Locale;

/**
 * LeetCode 125. Valid Palindrome (Easy)
 * https://leetcode.com/problems/valid-palindrome/
 *
 * Lowercase all letters in s and ignore everything that is not a letter or
 * a digit. Return true if the result reads the same forwards and backwards.
 *
 * Constraints: 1 <= s.length() <= 200,000, and s is printable ASCII.
 */
class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while(left < right){
            char a = s.charAt(left);
            char b = s.charAt(right);
            if(!Character.isLetterOrDigit(a)){
                left ++;
            } else if (!Character.isLetterOrDigit(b)){
                right --;
            } else if(Character.toLowerCase(a) != Character.toLowerCase(b)){
                return false;
            } else {
                left++;
                right--;
            }
        }
        return true;
    }
        public static void main(String[] args){
            Solution solution = new Solution();
            System.out.println(solution.isPalindrome("tacocat"));
            System.out.println(solution.isPalindrome("tabacat"));
        }

}
