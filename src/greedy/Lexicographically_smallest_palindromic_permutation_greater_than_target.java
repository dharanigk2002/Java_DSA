/*
Lexicographically Smallest Palindromic Permutation Greater Than Target

You are given two strings s and target, each of length n, consisting of lowercase English letters.

Return the lexicographically smallest string that is both a palindromic permutation of s and strictly greater than target. If no such permutation exists, return an empty string.

https://leetcode.com/problems/lexicographically-smallest-palindromic-permutation-greater-than-target/description/
*/

private String result="";
private boolean solve(int[] map, String target, StringBuilder result, char midChar, int i, boolean greater) {
    int n=target.length();
    if(i==n/2) {
        StringBuilder sb=new StringBuilder(result);
        if(midChar!=' ')
            sb.append(midChar);
        for(int j=result.length()-1;j>=0;j--)
            sb.append(result.charAt(j));
        String candidate=sb.toString();
        if(candidate.compareTo(target)>0) {
            this.result=candidate;
            return true;
        }
        return false;
    }
    for(char c='a';c<='z';c++) {
        if(map[c-97]==0 || (!greater && c<target.charAt(i)))
            continue;
        map[c-'a']--;
        result.append(c);
        if(solve(map, target, result, midChar, i+1, greater||c>target.charAt(i)))
            return true;
        map[c-'a']++;
        result.deleteCharAt(result.length()-1);
    }
    return false;
}

public String lexPalindromicPermutation(String s, String target) {
    int[] map=new int[26];
    for(char c:s.toCharArray())
        map[c-97]++;
    int oddCount=0;
    char midChar=' ';
    for(int i=0;i<26;i++)
        if((map[i]&1)==1) {
            oddCount++;
            midChar=(char)(i+97);
        }
    if(oddCount>1)
        return result;
    for(int i=0;i<26;i++)
        map[i]>>=1;
    solve(map, target, new StringBuilder(), midChar, 0, false);
    return result;
}

void main() {
    String s = "baba";
    String target = "abba";
    IO.println(lexPalindromicPermutation(s, target));
}