/*
Maximum Distance in Arrays

You are given m arrays, where each array is sorted in ascending order.

You can pick up two integers from two different arrays (each array picks one) and calculate the distance. We define the distance between two integers a and b to be their absolute difference |a - b|.

Return the maximum distance.

https://leetcode.com/problems/maximum-distance-in-arrays/description/
*/

public int maxDistance(List<List<Integer>> arrays) {
    int n=arrays.size(), ans=0;
    int minVal=arrays.getFirst().getFirst(), maxVal=arrays.getFirst().getLast();
    for(int i=1;i<n;i++) {
        int currMin=arrays.get(i).getFirst(), currMax=arrays.get(i).getLast();
        ans=Math.max(ans, Math.abs(minVal-currMax));
        ans=Math.max(ans, Math.abs(maxVal-currMin));
        minVal=Math.min(minVal, currMin);
        maxVal=Math.max(maxVal, currMax);
    }
    return ans;
}

void main(String[] args) {
    java.util.List<java.util.List<Integer>> arrays = new java.util.ArrayList<>(java.util.Arrays.asList(new java.util.ArrayList<Integer>(java.util.Arrays.asList(1, 2, 3)), new java.util.ArrayList<Integer>(java.util.Arrays.asList(4, 5)), new java.util.ArrayList<Integer>(java.util.Arrays.asList(1, 2, 3))));
    IO.println(maxDistance(arrays));
}