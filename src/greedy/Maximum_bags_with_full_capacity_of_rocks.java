/*
Maximum Bags With Full Capacity of Rocks

You have n bags numbered from 0 to n - 1. You are given two 0-indexed integer arrays capacity and rocks. The ith bag can hold a maximum of capacity[i] rocks and currently contains rocks[i] rocks. You are also given an integer additionalRocks, the number of additional rocks you can place in any of the bags.

Return the maximum number of bags that could have full capacity after placing the additional rocks in some bags.

https://leetcode.com/problems/maximum-bags-with-full-capacity-of-rocks/description/
*/

public int maximumBags(int[] capacity, int[] rocks, int additionalRocks) {
    int n=rocks.length, bags=0;
    int[] req=new int[n];
    for(int i=0;i<n;i++)
        req[i]=capacity[i]-rocks[i];
    Arrays.sort(req);
    for(int r:req)
        if(additionalRocks>=r) {
            additionalRocks-=r;
            bags++;
        } else
            break;
    return bags;
}

void main() {
    int[] capacity = new int[]{2, 3, 4, 5};
    int[] rocks = new int[]{1, 2, 4, 4};
    int additionalRocks = 2;
    IO.println(maximumBags(capacity, rocks, additionalRocks));
}