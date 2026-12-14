/*
Minimum Moves to Balance Circular Array

You are given a circular array balance of length n, where balance[i] is the net balance of person i.

In one move, a person can transfer exactly 1 unit of balance to either their left or right neighbor.

Return the minimum number of moves required so that every person has a non-negative balance. If it is impossible, return -1.

Note: You are guaranteed that at most 1 index has a negative balance initially.

https://leetcode.com/problems/minimum-moves-to-balance-circular-array/description/
*/

public long minMoves(int[] balance) {
    long total=0, moves=0;
    int idx=-1, n=balance.length;
    for(int i=0;i<n;i++) {
        total+=balance[i];
        if(balance[i]<0)
            idx=i;
    }
    if(total<0)
        return -1;
    if(idx==-1)
        return 0;
    int dist=1;
    while(balance[idx]<0) {
        int left=(idx-dist+n)%n, right=(idx+dist)%n;
        int sum=balance[left]+balance[right];
        moves+=(long)dist*Math.min(sum, -balance[idx]);
        balance[idx]+=sum;
        dist++;
    }
    return moves;
}

void main() {
    int[] balance = new int[]{5, 1, -4};
    IO.println(minMoves(balance));
}