/*
Smallest Divisible Digit Product I

You are given two integers n and t. Return the smallest number greater than or equal to n such that the product of its digits is divisible by t.

https://leetcode.com/problems/smallest-divisible-digit-product-i/description/
*/
private int getProduct(int n) {
    int product=1;
    while(n>0) {
        int digit=n%10;
        product*=digit;
        n/=10;
    }
    return product;
}

public int smallestNumber(int n, int t) {
    while(getProduct(n)%t!=0)
        n++;
    return n;
}

void main() {
    int n = 15;
    int t = 3;
    IO.println(smallestNumber(n, t));
}