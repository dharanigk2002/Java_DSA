/*
Set Intersection Size At Least Two

You are given a 2D integer array intervals where intervals[i] = [starti, endi] represents all the integers from starti to endi inclusively.

A containing set is an array nums where each interval from intervals has at least two integers in nums.

For example, if intervals = [[1,3], [3,7], [8,9]], then [1,2,4,7,8,9] and [2,3,4,8,9] are containing sets.
Return the minimum possible size of a containing set.

https://leetcode.com/problems/set-intersection-size-at-least-two/description/
*/

public int intersectionSizeTwo(int[][] intervals) {
    Arrays.sort(intervals, (a, b)->{
        if(a[1]!=b[1])
            return Integer.compare(a[1], b[1]);
        return Integer.compare(b[0], a[0]);
    });
    int total=2, first=intervals[0][1]-1, second=intervals[0][1];
    for(int i=1, n=intervals.length;i<n;i++) {
        int l=intervals[i][0];
        int r=intervals[i][1];
        if(l<=first)
            continue;
        if(l>second) {
            total+=2;
            first=r-1;
            second=r;
        } else {
            total++;
            first=second;
            second=r;
        }
    }
    return total;
}

void main() {
    int[][] intervals = new int[][]{{1, 3}, {3, 7}, {8, 9}};
    IO.println(intersectionSizeTwo(intervals));
}