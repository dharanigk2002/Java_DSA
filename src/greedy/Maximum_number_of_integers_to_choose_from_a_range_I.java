/*
Maximum Number of Integers to Choose From a Range I

You are given an integer array banned and two integers n and maxSum. You are choosing some number of integers following the below rules:

The chosen integers have to be in the range [1, n].
Each integer can be chosen at most once.
The chosen integers should not be in the array banned.
The sum of the chosen integers should not exceed maxSum.
Return the maximum number of integers you can choose following the mentioned rules.

https://leetcode.com/problems/maximum-number-of-integers-to-choose-from-a-range-i/description/
*/

public int maxCount(int[] banned, int n, int maxSum) {
    Set<Integer> set=new HashSet<>();
    int count=0;
    for(int num:banned)
        set.add(num);
    for(int i=1;i<=n;i++) {
        if(set.contains(i))
            continue;
        if(maxSum<i)
            break;
        maxSum-=i;
        count++;
    }
    return count;
}

void main() {
    int[] banned = new int[]{1, 6, 5};
    int n = 5;
    int maxSum = 6;
    IO.println(maxCount(banned, n, maxSum));
}