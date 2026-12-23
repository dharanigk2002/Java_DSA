/*
Subsequence After One Replacement

You are given two strings s and t consisting of lowercase English letters.

You may choose at most one index in s and replace the character at that index with any lowercase English letter.

Return true if it is possible to make s a subsequence of t; otherwise, return false.

https://leetcode.com/problems/subsequence-after-one-replacement/description/
*/

public boolean canMakeSubsequence(String s, String t) {
    int n=s.length(), m=t.length();
    if(n>m)
        return false;
    if(n==1)
        return true;

    int[] leftFreeIdx=new int[n];
    int[] rightFreeIdx=new int[n];
    for(int i=0;i<n;i++) {
        leftFreeIdx[i]=100000;
        rightFreeIdx[i]=-1;
    }

    for(int i=0, j=0;i<n && j<m;i++) {
        while(j<m && s.charAt(i)!=t.charAt(j))
            j++;
        if(j<m)
            leftFreeIdx[i]=++j;
    }

    for(int i=n-1, j=m-1;i>=0 && j>=0;i--) {
        while(j>=0 && s.charAt(i)!=t.charAt(j))
            j--;
        if(j>=0)
            rightFreeIdx[i]=--j;
    }

    for(int i=0;i<n;i++) {
        int leftIdx=i>0 ? leftFreeIdx[i-1] : 0;
        int rightIdx=i<n-1 ? rightFreeIdx[i+1] : m-1;
        if(leftIdx<=rightIdx)
            return true;
    }
    return false;
}

void main() {
    String s = "plane";
    String t = "apple";
    IO.println(canMakeSubsequence(s, t));
}