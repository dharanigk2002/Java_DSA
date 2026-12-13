/*
Maximum Manhattan Distance After K Changes

You are given a string s consisting of the characters 'N', 'S', 'E', and 'W', where s[i] indicates movements in an infinite grid:

'N' : Move north by 1 unit.
'S' : Move south by 1 unit.
'E' : Move east by 1 unit.
'W' : Move west by 1 unit.
Initially, you are at the origin (0, 0). You can change at most k characters to any of the four directions.

Find the maximum Manhattan distance from the origin that can be achieved at any time while performing the movements in order.

The Manhattan Distance between two cells (xi, yi) and (xj, yj) is |xi - xj| + |yi - yj|.

https://leetcode.com/problems/maximum-manhattan-distance-after-k-changes/description/
*/

public int maxDistance(String s, int k) {
    int x=0, y=0, max=0;
    for(int n=s.length(), i=0;i<n;i++) {
        char c=s.charAt(i);
        if(c=='N')
            x++;
        else if(c=='S')
            x--;
        else if(c=='E')
            y++;
        else
            y--;
        int distance=Math.abs(x)+Math.abs(y);
        max=Math.max(max, Math.min(i+1, distance+2*k));
    }
    return max;
}

void main() {
    String s = "NWSE";
    int k = 1;
    IO.println(maxDistance(s, k));
}