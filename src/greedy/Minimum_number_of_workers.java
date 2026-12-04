/*
Minimum Number of Workers

You are given an array arr[] of size n , where arr[i] denotes the range of working hours a person at position i can cover.

If arr[i] ≠ -1, the person at index i can work and cover the time interval [i - arr[i], i + arr[i]].
If arr[i] = -1, the person is unavailable and cannot cover any time.
Examples : if arr[i] = 0, the person is available only for interval i and if arr[i] = 1, the person is available for i-1, i and i+1.
The task is to find the minimum number of people required to cover the entire working day from 0 to n - 1. If it is not possible to fully cover the day, return -1.

https://www.geeksforgeeks.org/problems/minimum-sprinklers/1
*/

public int minMen(int[] arr) {
    int n = arr.length;
    int[] range = new int[n];
    Arrays.fill(range, -1);

    // Step 1: Record the furthest right index reachable from each left boundary
    for (int i = 0; i < n; i++) {
        if (arr[i] == -1) continue;
        int left = Math.max(0, i - arr[i]);
        int right = Math.min(n - 1, i + arr[i]);
        range[left] = Math.max(range[left], right);
    }
    int workers=0, max=-1, curr=-1;
    for(int i=0;i<n;i++) {
        max=Math.max(max, range[i]);
        if(i>max)
            return -1;
        if(i>curr) {
            curr=max;
            workers++;
        }
    }
    return workers;
}

void main() {
    int[] arr = {1, 2, 1, 0};
    IO.println(minMen(arr));
}