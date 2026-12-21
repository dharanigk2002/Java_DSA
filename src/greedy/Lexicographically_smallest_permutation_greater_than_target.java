/*
Lexicographically Smallest Permutation Greater Than Target

You are given two strings s and target, both having length n, consisting of lowercase English letters.

Return the lexicographically smallest permutation of s that is strictly greater than target. If no permutation of s is lexicographically strictly greater than target, return an empty string.

A string a is lexicographically strictly greater than a string b (of the same length) if in the first position where a and b differ, string a has a letter that appears later in the alphabet than the corresponding letter in b.

https://leetcode.com/problems/lexicographically-smallest-permutation-greater-than-target/description/
*/

private String result="";
private final boolean solve(int[] map, String target, int i, StringBuilder result, boolean greater) {
    int n=target.length();
    if(i==n) {
        if(greater) {
            this.result=result.toString();
            return true;
        }
        return false;
    }
    for(char ch='a';ch<='z';ch++) {
        if(map[ch-'a']==0 || (!greater && ch<target.charAt(i))) continue;
        map[ch-'a']--;
        result.append(ch);
        if(solve(map, target, i+1, result, greater||ch>target.charAt(i)))
            return true;
        result.deleteCharAt(result.length()-1);
        map[ch-'a']++;
    }
    return false;
}

public String lexGreaterPermutation(String s, String target) {
    int[] map=new int[26];
    for(char c:s.toCharArray())
        map[c-97]++;
    solve(map, target, 0, new StringBuilder(), false);
    return result;
}

void main() {
    String s = "abc";
    String target = "bba";
    IO.println(lexGreaterPermutation(s, target));
}