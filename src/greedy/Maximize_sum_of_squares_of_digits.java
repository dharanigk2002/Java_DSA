/*
Maximize Sum of Squares of Digits

You are given two positive integers num and sum.

A positive integer n is good if it satisfies both of the following:

The number of digits in n is exactly num.
The sum of digits in n is exactly sum.
The score of a good integer n is the sum of the squares of digits in n.

Return a string denoting the good integer n that achieves the maximum score. If there are multiple possible integers, return the maximum ​​​​​​​one. If no such integer exists, return an empty string.

https://leetcode.com/problems/maximize-sum-of-squares-of-digits/description/
*/

public String maxSumOfSquares(int num, int sum) {
    StringBuilder res=new StringBuilder();
    for(int i=sum/9;i>0;i--)
        res.append('9');
    if(sum%9>0)
        res.append(sum%9);
    while(res.length()<num)
        res.append('0');
    return res.length()==num ? res.toString() : "";
}

void main() {
    int num = 2;
    int sum = 17;
    IO.println(maxSumOfSquares(num, sum));
}