/*
Broken Calculator

There is a broken calculator that has the integer startValue on its display initially. In one operation, you can:

multiply the number on display by 2, or
subtract 1 from the number on display.
Given two integers startValue and target, return the minimum number of operations needed to display target on the calculator.

https://leetcode.com/problems/broken-calculator/description/
*/

public int brokenCalc(int startValue, int target) {
    if(target<=startValue)
        return startValue-target;
    if(target%2==0)
        return 1+brokenCalc(startValue, target/2);
    return 1+brokenCalc(startValue, target+1);
}

void main() {
    int startValue = 5;
    int target = 8;

    IO.println(brokenCalc(startValue, target));
}