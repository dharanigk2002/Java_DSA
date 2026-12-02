/*
Break a Palindrome

Given a palindromic string of lowercase English letters palindrome, replace exactly one character with any lowercase English letter so that the resulting string is not a palindrome and that it is the lexicographically smallest one possible.

Return the resulting string. If there is no way to replace a character to make it not a palindrome, return an empty string.

A string a is lexicographically smaller than a string b (of the same length) if in the first position where a and b differ, a has a character strictly smaller than the corresponding character in b. For example, "abcc" is lexicographically smaller than "abcd" because the first position they differ is at the fourth character, and 'c' is smaller than 'd'.

https://leetcode.com/problems/break-a-palindrome/description/
*/

public String breakPalindrome(String palindrome) {
    int n=palindrome.length();
    if(n==1)
        return "";
    int i=0;
    char[] ch=palindrome.toCharArray();
    for(;i<n/2;i++)
        if(ch[i]!='a') {
            ch[i]='a';
            return String.valueOf(ch);
        }
    ch[n-1]='b';
    return String.valueOf(ch);
}

void main() {
    String palindrome = "abccba";
    IO.println(breakPalindrome(palindrome));
}