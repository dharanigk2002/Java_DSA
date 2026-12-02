/*
Minimum Number of Taps to Open to Water a Garden

There is a one-dimensional garden on the x-axis. The garden starts at the point 0 and ends at the point n. (i.e., the length of the garden is n).

There are n + 1 taps located at points [0, 1, ..., n] in the garden.

Given an integer n and an integer array ranges of length n + 1 where ranges[i] (0-indexed) means the i-th tap can water the area [i - ranges[i], i + ranges[i]] if it was open.

Return the minimum number of taps that should be open to water the whole garden, If the garden cannot be watered return -1.

https://leetcode.com/problems/minimum-number-of-taps-to-open-to-water-a-garden/description/
*/

public int minTaps(int n, int[] ranges) {
    int[] range=new int[n+1];
    for(int i=0;i<=n;i++) {
        int left=Math.max(0, i-ranges[i]), right=Math.min(n, i+ranges[i]);
        range[left]=Math.max(range[left], right);
    }
    int taps=0, maxEnd=0, curr=0;
    for(int i=0;i<n;i++) {
        maxEnd=Math.max(maxEnd, range[i]);
        if(i>=maxEnd)
            return -1;
        if(i==curr) {
            curr=maxEnd;
            taps++;
        }
    }
    return taps;
}

void main() {
    int n = 5;
    int[] ranges = new int[]{3, 4, 1, 1, 0, 0};
    IO.println(minTaps(n, ranges));
}