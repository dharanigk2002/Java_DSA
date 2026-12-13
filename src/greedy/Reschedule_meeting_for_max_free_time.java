/*
Reschedule Meetings for Maximum Free Time II

You are given an integer eventTime denoting the duration of an event. You are also given two integer arrays startTime and endTime, each of length n.

These represent the start and end times of n non-overlapping meetings that occur during the event between time t = 0 and time t = eventTime, where the ith meeting occurs during the time [startTime[i], endTime[i]].

You can reschedule at most one meeting by moving its start time while maintaining the same duration, such that the meetings remain non-overlapping, to maximize the longest continuous period of free time during the event.

Return the maximum amount of free time possible after rearranging the meetings.

Note that the meetings can not be rescheduled to a time outside the event and they should remain non-overlapping.

Note: In this version, it is valid for the relative ordering of the meetings to change after rescheduling one meeting.
*/

public int maxFreeTime(int eventTime, int[] startTime, int[] endTime) {
    int n=startTime.length;
    int[] left=new int[n];
    int[] right=new int[n];
    left[0]=startTime[0];
    right[n-1]=eventTime-endTime[n-1];
    for(int i=1;i<n;i++) {
        int freeTime=startTime[i]-endTime[i-1];
        left[i]=Math.max(left[i-1], freeTime);
    }
    for(int i=n-2;i>=0;i--) {
        int freeTime=startTime[i+1]-endTime[i];
        right[i]=Math.max(right[i+1], freeTime);
    }
    int max=0;
    for(int i=0;i<n;i++) {
        int lb=(i==0) ? 0 : endTime[i-1];
        int rb=(i==n-1) ? eventTime : startTime[i+1];
        int duration=endTime[i]-startTime[i];
        max=Math.max(max, rb-lb-duration);
        if(i>0 && left[i-1]>=duration)
            max=Math.max(max, rb-lb);
        if(i+1<n && right[i+1]>=duration)
            max=Math.max(max, rb-lb);
    }
    return max;
}

void main() {
    int eventTime = 5;
    int[] startTime = new int[]{1, 3};
    int[] endTime = new int[]{2, 5};
    IO.println(maxFreeTime(eventTime, startTime, endTime));
}