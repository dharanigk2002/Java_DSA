/*
Find the Lexicographically Smallest Valid Sequence

You are given two strings word1 and word2.

A string x is called almost equal to y if you can change at most one character in x to make it identical to y.

A sequence of indices seq is called valid if:

The indices are sorted in ascending order.
Concatenating the characters at these indices in word1 in the same order results in a string that is almost equal to word2.
Return an array of size word2.length representing the lexicographically smallest valid sequence of indices. If no such sequence of indices exists, return an empty array.

Note that the answer must represent the lexicographically smallest array, not the corresponding string formed by those indices.

https://leetcode.com/problems/find-the-lexicographically-smallest-valid-sequence/description/
*/

public int[] validSequence(String word1, String word2) {
    int n=word1.length(), m=word2.length();
    int j=m-1;
    int[] last=new int[m];
    for(int i=n-1;i>=0 && j>=0;i--)
        if(word1.charAt(i)==word2.charAt(j))
            last[j--]=i;
    int[] result=new int[m];
    j=0;
    boolean canSkip=true;
    for(int i=0;i<n && j<m;i++)
        if(word1.charAt(i)==word2.charAt(j))
            result[j++]=i;
        else if(canSkip && (j==m-1 || i<last[j+1])) {
            canSkip=false;
            result[j++]=i;
        }
    return j==m ? result : new int[0];
}

void main() {
    String word1 = "vbcca";
    String word2 = "abc";
    int[] res=validSequence(word1, word2);
    IO.println(Arrays.toString(res));
}