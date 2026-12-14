/*
Smallest Palindromic Rearrangement I

You are given a palindromic string s.

Return the lexicographically smallest palindromic permutation of s.

https://leetcode.com/problems/smallest-palindromic-rearrangement-i/description/
*/

public String smallestPalindrome(String s) {
    int n=s.length();
    int[] map=new int[26];
    for(int i=0;i<n/2;i++)
        map[s.charAt(i)-'a']++;
    StringBuilder sb=new StringBuilder();
    for(int i=0;i<26;i++)
        for(int j=0;j<map[i];j++)
            sb.append((char)(i+97));
    if(n%2==1)
        sb.append(s.charAt(n/2));
    for(int i=sb.length()-1-n%2;i>=0;i--)
        sb.append(sb.charAt(i));
    return sb.toString();
}

void main() {
    String s = "babab";
    IO.println(smallestPalindrome(s));
}