/*
Maximum Number of Operations to Move Ones to the End

You are given a binary string s.

You can perform the following operation on the string any number of times:

Choose any index i from the string where i + 1 < s.length such that s[i] == '1' and s[i + 1] == '0'.
Move the character s[i] to the right until it reaches the end of the string or another '1'. For example, for s = "010010", if we choose i = 1, the resulting string will be s = "000110".
Return the maximum number of operations that you can perform.

https://leetcode.com/problems/maximum-number-of-operations-to-move-ones-to-the-end/description/
*/

public int maxOperations(String s) {
    int n=s.length(), i=0, count1=0, result=0;
    while(i<n) {
        if(s.charAt(i)=='1') {
            count1++;
            i++;
            continue;
        }
        result+=count1;
        while(i<n && s.charAt(i)=='0')
            i++;
    }
    return result;
}

void main() {
    String s = "1001101";
    IO.println(maxOperations(s));
}