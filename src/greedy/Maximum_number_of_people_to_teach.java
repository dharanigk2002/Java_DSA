/*
Minimum Number of People to Teach

On a social network consisting of m users and some friendships between users, two users can communicate with each other if they know a common language.

You are given an integer n, an array languages, and an array friendships where:

There are n languages numbered 1 through n,
languages[i] is the set of languages the i​​​​​​th​​​​ user knows, and
friendships[i] = [u​​​​​​i​​​, v​​​​​​i] denotes a friendship between the users u​​​​​​​​​​​i​​​​​ and vi.
You can choose one language and teach it to some users so that all friends can communicate with each other. Return the minimum number of users you need to teach.

Note that friendships are not transitive, meaning if x is a friend of y and y is a friend of z, this doesn't guarantee that x is a friend of z.

https://leetcode.com/problems/minimum-number-of-people-to-teach/description/
*/

private boolean check(Set<Integer>[] set, int p1, int p2) {
    for(int l:set[p1])
        if(set[p2].contains(l))
            return false;
    return true;
}

public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
    int m=languages.length;
    Set<Integer>[] lang=new Set[m+1];
    for(int i=1;i<=m;i++) {
        lang[i]=new HashSet();
        for(int l:languages[i-1])
            lang[i].add(l);
    }
    Set<Integer> badFriends=new HashSet();
    for(int[] f:friendships)
        if(check(lang, f[0], f[1])) {
            badFriends.add(f[0]);
            badFriends.add(f[1]);
        }
    int max=0;
    for(int l=1;l<=n;l++) {
        int known=0;
        for(int fr:badFriends)
            if(lang[fr].contains(l))
                known++;
        max=Math.max(max, known);
    }
    return badFriends.size()-max;
}

void main() {
    int n = 3;
    int[][] languages = new int[][]{{2}, {1, 3}, {1, 2}, {3}};
    int[][] friendships = new int[][]{{1, 4}, {1, 2}, {3, 4}, {2, 3}};
    IO.println(minimumTeachings(n, languages, friendships));
}