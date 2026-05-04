import java.util.*;

class Solution {
    public static int maxCyclicSubstringSum(String s) {
        int n = s.length();
        String doubled = s + s;

        int[] freq = new int[26];
        int left = 0, sum = 0, maxSum = 0;

        for (int right = 0; right < 2 * n; right++) {
            int val = doubled.charAt(right) - 'a';
            sum += (val + 1);
            freq[val]++;

            // Remove duplicates
            while (freq[val] > 1 || (right - left + 1) > n) {
                int leftVal = doubled.charAt(left) - 'a';
                sum -= (leftVal + 1);
                freq[leftVal]--;
                left++;
            }

            maxSum = Math.max(maxSum, sum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        String s = "abca";
        System.out.println(maxCyclicSubstringSum(s)); // Output: 6
    }
}