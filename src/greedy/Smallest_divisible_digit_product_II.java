/*
Smallest Divisible Digit Product II

You are given a string num which represents a positive integer, and an integer t.

A number is called zero-free if none of its digits are 0.

Return a string representing the smallest zero-free number greater than or equal to num such that the product of its digits is divisible by t. If no such number exists, return "-1".

https://leetcode.com/problems/smallest-divisible-digit-product-ii/description/
*/

private final long gcd(long a, long b) {
    if(b==0)
        return a;
    return gcd(b, a%b);
}

public String smallestNumber(String num, long t) {
    long factor=t;
    for(int digit:new int[]{2, 3, 5, 7})
        while(factor%digit==0)
            factor/=digit;
    if(factor!=1)
        return "-1";
    int n=num.length();
    long[] requiredFactor=new long[n+1];
    requiredFactor[0]=t;
    int firstZero=n-1;
    for(int i=0;i<n;i++) {
        if(num.charAt(i)=='0') {
            firstZero=i;
            break;
        }
        requiredFactor[i+1]=requiredFactor[i]/gcd(requiredFactor[i], num.charAt(i)-'0');
    }
    if(requiredFactor[n]==1)
        return num;
    char[] digits=num.toCharArray();
    for(int i=firstZero;i>=0;i--) {
        while(++digits[i]<='9') {
            long currentNeed=requiredFactor[i]/gcd(requiredFactor[i], digits[i]-'0');
            int largestDigit=9;
            for(int j=n-1;j>i;j--) {
                while(currentNeed % largestDigit!=0)
                    largestDigit--;
                currentNeed/=largestDigit;
                digits[j]=(char)('0'+largestDigit);
            }
            if(currentNeed==1)
                return String.valueOf(digits);
        }
    }
    StringBuilder result=new StringBuilder();
    long rem=t;
    for(int digit=9;digit>1;digit--)
        while(rem%digit==0) {
            result.append((char)('0'+digit));
            rem/=digit;
        }
    int onesNeeded=Math.max(0, n+1-result.length());
    for(int i=0;i<onesNeeded;i++)
        result.append('1');
    return result.reverse().toString();
}

void main() {
    String num = "1234";
    long t = 256L;
    IO.println(smallestNumber(num, t));
}