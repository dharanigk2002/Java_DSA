/*
Minimum Rounds to Complete All Tasks

You are given a 0-indexed integer array tasks, where tasks[i] represents the difficulty level of a task. In each round, you can complete either 2 or 3 tasks of the same difficulty level.

Return the minimum rounds required to complete all the tasks, or -1 if it is not possible to complete all the tasks.

https://leetcode.com/problems/minimum-rounds-to-complete-all-tasks/description/
https://leetcode.com/problems/minimum-number-of-operations-to-make-array-empty/description/
*/

public int minimumRounds(int[] tasks) {
    Map<Integer, Integer> map=new HashMap();
    for(int n:tasks)
        map.put(n, map.getOrDefault(n, 0)+1);
    int res=0;
    for(int val:map.values()) {
        if(val==1)
            return -1;
        else
            res+=(val+2)/3;
    }
    return res;
}

void main() {
    int[] tasks = new int[]{2, 2, 3, 3, 2, 4, 4, 4, 4, 4};
    IO.println(minimumRounds(tasks));
}