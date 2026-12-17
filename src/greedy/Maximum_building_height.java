/*
Maximum Building Height

You want to build n new buildings in a city. The new buildings will be built in a line and are labeled from 1 to n.

However, there are city restrictions on the heights of the new buildings:

The height of each building must be a non-negative integer.
The height of the first building must be 0.
The height difference between any two adjacent buildings cannot exceed 1.
Additionally, there are city restrictions on the maximum height of specific buildings. These restrictions are given as a 2D integer array restrictions where restrictions[i] = [idi, maxHeighti] indicates that building idi must have a height less than or equal to maxHeighti.

It is guaranteed that each building will appear at most once in restrictions, and building 1 will not be in restrictions.

Return the maximum possible height of the tallest building.

https://leetcode.com/problems/maximum-building-height/description/
*/
public int maxBuilding(int n, int[][] restrictions) {
    int m=restrictions.length;
    int[][] rest=new int[m+2][2];
    rest[0]=new int[]{1, 0};
    rest[1]=new int[]{n, n-1};
    for(int i=0;i<m;i++)
        rest[i+2]=restrictions[i];
    Arrays.sort(rest, (a, b)->Integer.compare(a[0], b[0]));
    m+=2;
    // left to right
    for(int i=1;i<m;i++) {
        int d=rest[i][0]-rest[i-1][0];
        rest[i][1]=Math.min(rest[i][1], rest[i-1][1]+d);
    }

    // right to left
    for(int i=m-2;i>=0;i--) {
        int d=rest[i+1][0]-rest[i][0];
        rest[i][1]=Math.min(rest[i][1], rest[i+1][1]+d);
    }

    int max=0;
    for(int i=1;i<m;i++) {
        int leftPos=rest[i-1][0], currPos=rest[i][0];
        int leftHt=rest[i-1][1], currHt=rest[i][1];
        int d=currPos-leftPos;
        int htDiff=Math.abs(leftHt-currHt);
        max=Math.max(max, Math.max(leftHt, currHt)+(d-htDiff)/2);
    }
    return max;
}

void main() {
    int n = 10;
    int[][] restrictions = new int[][]{{5, 3}, {2, 5}, {7, 4}, {10, 3}};
    IO.println(maxBuilding(n, restrictions));
}