/*
Optimal Partition of String

Given a string s, partition the string into one or more substrings such that the characters in each substring are unique. That is, no letter appears in a single substring more than once.

Return the minimum number of substrings in such a partition.

Note that each character should belong to exactly one substring in a partition.

https://leetcode.com/problems/optimal-partition-of-string/description/
*/

public int partitionString(String s) {
    int mask=0, count=1;
    for(char c:s.toCharArray()) {
        int bit=(1<<(c-97));
        if((mask & bit)!=0) {
            mask=0;
            count++;
        }
        mask|=bit;
    }
    return count;
}

void main() {
    String s = "abacaba";
    IO.println(partitionString(s));
}