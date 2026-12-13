/*
Max Difference You Can Get From Changing an Integer

You are given an integer num. You will apply the following steps to num two separate times:

Pick a digit x (0 <= x <= 9).
Pick another digit y (0 <= y <= 9). Note y can be equal to x.
Replace all the occurrences of x in the decimal representation of num by y.
Let a and b be the two results from applying the operation to num independently.

Return the max difference between a and b.

Note that neither a nor b may have any leading zeros, and must not be 0.

https://leetcode.com/problems/max-difference-you-can-get-from-changing-an-integer/description/
*/

public int maxDiff(int num) {
    String s=String.valueOf(num);
    int n=s.length();
    char maxReplace=' ', minReplace=' ', by=' ';
    for(int i=0;i<n;i++)
        if(s.charAt(i)!='9') {
            maxReplace=s.charAt(i);
            break;
        }
    String a=s.replace(maxReplace, '9');
    if(s.charAt(0)!='1') {
        minReplace=s.charAt(0);
        by='1';
    } else {
        for(int i=1;i<n;i++)
            if(s.charAt(i)!='0' && s.charAt(i)!='1') {
                minReplace=s.charAt(i);
                by='0';
                break;
            }
    }
    String b=s.replace(minReplace, by);
    return Integer.parseInt(a)-Integer.parseInt(b);
}

void main() {
    int num = 555;
    IO.println(maxDiff(num));
}