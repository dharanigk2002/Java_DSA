/*
Minimum Time to Make Rope Colorful

Alice has n balloons arranged on a rope. You are given a 0-indexed string colors where colors[i] is the color of the ith balloon.

Alice wants the rope to be colorful. She does not want two consecutive balloons to be of the same color, so she asks Bob for help. Bob can remove some balloons from the rope to make it colorful. You are given a 0-indexed integer array neededTime where neededTime[i] is the time (in seconds) that Bob needs to remove the ith balloon from the rope.

Return the minimum time Bob needs to make the rope colorful.

https://leetcode.com/problems/minimum-time-to-make-rope-colorful/description/
*/

public int minCost(String colors, int[] neededTime) {
    int totalTime=0, max=0, time=0;
    for(int n=colors.length(), i=0;i<n;i++) {
        if(i>0 && colors.charAt(i)!=colors.charAt(i-1)) {
            time+=totalTime-max;
            max=totalTime=0;
        }
        totalTime+=neededTime[i];
        max=Math.max(max, neededTime[i]);
    }
    return time+=totalTime-max;
}

void main() {
    String colors = "aabaa";
    int[] neededTime = new int[]{1, 2, 3, 4, 1};
    IO.println(minCost(colors, neededTime));
}