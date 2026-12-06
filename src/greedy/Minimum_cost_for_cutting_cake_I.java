/*
Minimum Cost for Cutting Cake I

There is an m x n cake that needs to be cut into 1 x 1 pieces.

You are given integers m, n, and two arrays:

horizontalCut of size m - 1, where horizontalCut[i] represents the cost to cut along the horizontal line i.
verticalCut of size n - 1, where verticalCut[j] represents the cost to cut along the vertical line j.
In one operation, you can choose any piece of cake that is not yet a 1 x 1 square and perform one of the following cuts:

Cut along a horizontal line i at a cost of horizontalCut[i].
Cut along a vertical line j at a cost of verticalCut[j].
After the cut, the piece of cake is divided into two distinct pieces.

The cost of a cut depends only on the initial cost of the line and does not change.

Return the minimum total cost to cut the entire cake into 1 x 1 pieces.

https://leetcode.com/problems/minimum-cost-for-cutting-cake-i/description/
*/

public int minimumCost(int m, int n, int[] h, int[] v) {
    int total=0, vertical=1, horizantal=1, i=m-2, j=n-2;
    Arrays.sort(h);
    Arrays.sort(v);
    while(i>=0 && j>=0) {
        if(h[i]>=v[j]) {
            total+=vertical*h[i--];
            horizantal++;
        } else {
            total+=horizantal*v[j--];
            vertical++;
        }
    }
    while(i>=0) {
        total+=vertical*h[i--];
        horizantal++;
    }
    while(j>=0) {
        total+=horizantal*v[j--];
        vertical++;
    }
    return total;
}

void main() {
    int m = 3;
    int n = 2;
    int[] horizontalCut = new int[]{1, 3};
    int[] verticalCut = new int[]{5};
    IO.println(minimumCost(m, n, horizontalCut, verticalCut));
}