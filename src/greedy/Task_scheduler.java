/*
Task Scheduler

You are given an array of CPU tasks, each labeled with a letter from A to Z, and a number n. Each CPU interval can be idle or allow the completion of one task. Tasks can be completed in any order, but there's a constraint: there has to be a gap of at least n intervals between two tasks with the same label.

Return the minimum number of CPU intervals required to complete all tasks.

https://leetcode.com/problems/task-scheduler/description/
*/

public int leastInterval(char[] tasks, int n) {
        /*Map<Character, Integer> freq=new HashMap();
        for(char i:tasks)
            freq.put(i, freq.getOrDefault(i, 0)+1);
        Queue<Integer> pq=new PriorityQueue<>((a, b)->b-a);
        for(int i:freq.values())
            pq.add(i);
        int time=0;
        while(!pq.isEmpty()) {
            List<Integer> temp=new ArrayList<>();
            for(int i=0;i<=n;i++)
                if(!pq.isEmpty())
                    temp.add(pq.poll());
            for(int val:temp)
                if(--val>0)
                    pq.offer(val);
            time+=pq.isEmpty()?temp.size():n+1;
        }
        return time;*/
    int[] freq=new int[26];
    int maxFreq=0, group=0;
    for(char ch:tasks)
        freq[ch-65]++;
    for(int i:freq) {
        if(i>maxFreq) {
            maxFreq=i;
            group=1;
        } else if(maxFreq==i)
            group++;
    }
    return Math.max(tasks.length, (1+n)*(maxFreq-1)+group);
}

void main() {
    char[] tasks = new char[]{'A', 'C', 'A', 'B', 'D', 'B'};
    int n = 1;
    IO.println(leastInterval(tasks, n));
}