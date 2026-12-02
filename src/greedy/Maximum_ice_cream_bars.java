/*
Maximum Ice Cream Bars

It is a sweltering summer day, and a boy wants to buy some ice cream bars.

At the store, there are n ice cream bars. You are given an array costs of length n, where costs[i] is the price of the ith ice cream bar in coins. The boy initially has coins coins to spend, and he wants to buy as many ice cream bars as possible.

Note: The boy can buy the ice cream bars in any order.

Return the maximum number of ice cream bars the boy can buy with coins coins.

You must solve the problem by counting sort.

https://leetcode.com/problems/maximum-ice-cream-bars/description/
*/

public int maxIceCream(int[] costs, int coins) {
    Arrays.sort(costs);
    int bars=0;
    for(int cost:costs) {
        if(cost>coins)
            break;
        coins-=cost;
        bars++;
    }
    return bars;
}

void main() {
    int[] costs = new int[]{1, 3, 2, 4, 1};
    int coins = 7;
    IO.println(maxIceCream(costs, coins));
}