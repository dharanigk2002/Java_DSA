/*
Partitioning Into Minimum Number Of Deci-Binary Numbers

A decimal number is called deci-binary if each of its digits is either 0 or 1 without any leading zeros. For example, 101 and 1100 are deci-binary, while 112 and 3001 are not.

Given a string n that represents a positive decimal integer, return the minimum number of positive deci-binary numbers needed so that they sum up to n.

https://leetcode.com/problems/partitioning-into-minimum-number-of-deci-binary-numbers/description/
*/

public int minPartitions(String n) {
    int max=0;
    for(char c:n.toCharArray())
        max=Math.max(max, c-48);
    return max;
}

void main() {
    String n = "82734";
    IO.println(minPartitions(n));
}