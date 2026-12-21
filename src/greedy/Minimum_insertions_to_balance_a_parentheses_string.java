/*
Minimum Insertions to Balance a Parentheses String

You are given a parentheses string s containing only the characters '(' and ')'. A parentheses string is balanced if it can be formed using the following rules:

The empty string is balanced.
If A is balanced, then '(' + A + '))' is balanced.
If A and B are balanced, then their concatenation is balanced.
In other words, every left parenthesis '(' must have a corresponding pair of two consecutive right parentheses '))' that comes after it, and every right parenthesis must belong to exactly one such matching pair.

For example, "())", "())(())))" and "(())())))" are balanced, while ")()", "()))" and "(()))" are not balanced.

You can insert the characters '(' and ')' at any position of the string to balance it if needed.

Return the minimum number of insertions needed to make s balanced.

https://leetcode.com/problems/minimum-insertions-to-balance-a-parentheses-string/description/
*/

public int minInsertions(String s) {
    int result=0, open=0, n=s.length(), i=0;
    while(i<n) {
        char c=s.charAt(i);
        if(c=='(') {
            open++;
            i++;
        } else {
            if(open>0)
                open--;
            else
                result++;
            if(i<n-1 && s.charAt(i+1)==')')
                i+=2;
            else {
                result++;
                i++;
            }
        }
    }
    return result+open*2;
}

void main() {
    String s = "(()))";
    IO.println(minInsertions(s));
}