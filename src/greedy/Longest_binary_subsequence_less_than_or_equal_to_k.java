/*
Longest Binary Subsequence Less Than or Equal to K

You are given a binary string s and a positive integer k.

Return the length of the longest subsequence of s that makes up a binary number less than or equal to k.

Note:

The subsequence can contain leading zeroes.
The empty string is considered to be equal to 0.
A subsequence is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters.
*/

public int longestSubsequence(String s, int k) {
    int len = 0;
    long sum = 0;
    int n = s.length();

    for (int i = n - 1; i >= 0; i--) {
        char c = s.charAt(i);

        if (c == '0') {
            len++;
        } else if(len<31) {
            long power = (1L << len);

            if (power+sum <= k) {
                sum += power;
                len++;
            }
        }
    }

    return len;
}

void main() {
    String s = "1001010";
    int k = 5;
    IO.println(longestSubsequence(s, k));
}