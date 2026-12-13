/*
Maximize Subarrays After Removing One Conflicting Pair

You are given an integer n which represents an array nums containing the numbers from 1 to n in order. Additionally, you are given a 2D array conflictingPairs, where conflictingPairs[i] = [a, b] indicates that a and b form a conflicting pair.

Remove exactly one element from conflictingPairs. Afterward, count the number of non-empty subarrays of nums which do not contain both a and b for any remaining conflicting pair [a, b].

Return the maximum number of subarrays possible after removing exactly one conflicting pair.

https://leetcode.com/problems/maximize-subarrays-after-removing-one-conflicting-pair/description/
*/

public long maxSubarrays(int n, int[][] pairs) {
    for(int[] pair:pairs)
        if(pair[0]>pair[1]) {
            int temp=pair[0];
            pair[0]=pair[1];
            pair[1]=temp;
        }
    Arrays.sort(pairs, (a, b)->Integer.compare(a[1], b[1]));
    long blocked=0, maxProfit=0, profit=0;
    int max1=0, max2=0;
    for(int i=0, m=pairs.length;i<m;i++) {
        int start=pairs[i][0];
        int end=(i==m-1) ? n+1 : pairs[i+1][1];
        if(start>max1) {
            max2=max1;
            max1=start;
            profit=0;
        } else if(start>max2)
            max2=start;
        long gap=end-pairs[i][1];
        profit+=(max1-max2)*gap;
        blocked+=max1*gap;
        maxProfit=Math.max(maxProfit, profit);
    }
    long total=(long)n*(n+1)/2;
    return total-blocked+maxProfit;
}

void main() {
    int n = 5;
    int[][] conflictingPairs = new int[][]{{1, 2}, {2, 5}, {3, 5}};
    IO.println(maxSubarrays(n, conflictingPairs));
}