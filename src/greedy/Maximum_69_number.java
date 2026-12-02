/*
Maximum 69 Number

You are given a positive integer num consisting only of digits 6 and 9.

Return the maximum number you can get by changing at most one digit (6 becomes 9, and 9 becomes 6).

https://leetcode.com/problems/maximum-69-number/description/
*/

public int maximum69Number (int num) {
    int d=10000;
    while(d>0) {
        int digit=(num/d)%10;
        if(digit==6)
            return num+3*d;
        d/=10;
    }
    return num;
}

void main() {
    int num = 9669;
    IO.println(maximum69Number(num));
}