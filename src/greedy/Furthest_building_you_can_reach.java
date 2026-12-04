/*
Furthest Building You Can Reach

You are given an integer array heights representing the heights of buildings, some bricks, and some ladders.

You start your journey from building 0 and move to the next building by possibly using bricks or ladders.

While moving from building i to building i+1 (0-indexed),

If the current building's height is greater than or equal to the next building's height, you do not need a ladder or bricks.
If the current building's height is less than the next building's height, you can either use one ladder or (h[i+1] - h[i]) bricks.
Return the furthest building index (0-indexed) you can reach if you use the given ladders and bricks optimally.

https://leetcode.com/problems/furthest-building-you-can-reach/description/
*/

public int furthestBuilding(int[] h, int bricks, int ladders) {
    Queue<Integer> q=new PriorityQueue<>(Collections.reverseOrder());
    int i=0, n=h.length;
    for(;i<n-1;i++) {
        int diff=h[i+1]-h[i];
        if(diff<=0)
            continue;
        if(bricks>=diff) {
            q.add(diff);
            bricks-=diff;
        } else if(ladders>0) {
            int prevDiff=!q.isEmpty() ? q.peek() : 0;
            if(prevDiff>diff) {
                bricks+=q.poll();
                bricks-=diff;
                q.add(diff);
            }
            ladders--;
        } else
            break;
    }
    return i;
}

void main() {
    int[] heights = new int[]{4, 2, 7, 6, 9, 14, 12};
    int bricks = 5;
    int ladders = 1;
    IO.println(furthestBuilding(heights, bricks, ladders));
}