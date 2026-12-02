/*
Minimum Deletions to Make Character Frequencies Unique

A string s is called good if there are no two different characters in s that have the same frequency.

Given a string s, return the minimum number of characters you need to delete to make s good.

The frequency of a character in a string is the number of times it appears in the string. For example, in the string "aab", the frequency of 'a' is 2, while the frequency of 'b' is 1.

https://leetcode.com/problems/minimum-deletions-to-make-character-frequencies-unique/description/
*/
public int minDeletions(String s) {
    int[] map=new int[26];
    for(char c:s.toCharArray())
        map[c-97]++;
    Set<Integer> set=new HashSet();
    int del=0;
    for(int i=0;i<26;i++)
        while(map[i]>0 && !set.add(map[i])) {
            map[i]--;
            del++;
        }
    return del;
}

void main() {
    String s = "aaabbbcc";
    IO.println(minDeletions(s));
}