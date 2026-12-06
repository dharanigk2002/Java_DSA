/*
Minimum Domino Rotations For Equal Row

In a row of dominoes, tops[i] and bottoms[i] represent the top and bottom halves of the ith domino. (A domino is a tile with two numbers from 1 to 6 - one on each half of the tile.)

We may rotate the ith domino, so that tops[i] and bottoms[i] swap values.

Return the minimum number of rotations so that all the values in tops are the same, or all the values in bottoms are the same.

If it cannot be done, return -1.

https://leetcode.com/problems/minimum-domino-rotations-for-equal-row/description/
*/

private final int find(int[] A, int[] B, int num) {
    int n=A.length, top=0, bottom=0;
    for(int i=0;i<n;i++) {
        if(A[i]==num || B[i]==num) {
            top+=(A[i]!=num) ? 1 : 0;
            bottom+=(B[i]!=num) ? 1 : 0;
        } else
            return -1;
    }
    return Math.min(top, bottom);
}

public int minDominoRotations(int[] tops, int[] bottoms) {
    int min=Integer.MAX_VALUE;
    for(int i=1;i<=6;i++) {
        int curr=find(tops, bottoms, i);
        if(curr==-1)
            continue;
        min=Math.min(min, curr);
    }
    return min==Integer.MAX_VALUE ? -1 : min;
}

void main() {
    int[] tops = new int[]{2, 1, 2, 4, 2, 2};
    int[] bottoms = new int[]{5, 2, 6, 2, 3, 2};
    IO.println(minDominoRotations(tops, bottoms));
}