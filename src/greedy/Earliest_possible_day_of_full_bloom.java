/*
Earliest Possible Day of Full Bloom

You have n flower seeds. Every seed must be planted first before it can begin to grow, then bloom. Planting a seed takes time and so does the growth of a seed. You are given two 0-indexed integer arrays plantTime and growTime, of length n each:

plantTime[i] is the number of full days it takes you to plant the ith seed. Every day, you can work on planting exactly one seed. You do not have to work on planting the same seed on consecutive days, but the planting of a seed is not complete until you have worked plantTime[i] days on planting it in total.
growTime[i] is the number of full days it takes the ith seed to grow after being completely planted. After the last day of its growth, the flower blooms and stays bloomed forever.
From the beginning of day 0, you can plant the seeds in any order.

Return the earliest possible day where all seeds are blooming.

https://leetcode.com/problems/earliest-possible-day-of-full-bloom/description/
*/

public int earliestFullBloom(int[] plantTime, int[] growTime) {
    int n=growTime.length;
    int[][] pairs=new int[n][2];
    for(int i=0;i<n;i++)
        pairs[i]=new int[]{plantTime[i], growTime[i]};
    Arrays.sort(pairs, (a, b)->Integer.compare(b[1], a[1]));
    int minDay=0, prevDay=0;
    for(int[] p:pairs) {
        prevDay+=p[0];
        minDay=Math.max(minDay, prevDay+p[1]);
    }
    return minDay;
}

void main() {
    int[] plantTime = new int[]{1, 2, 3, 2};
    int[] growTime = new int[]{2, 1, 2, 1};

    IO.println(earliestFullBloom(plantTime, growTime));
}