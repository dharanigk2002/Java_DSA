/*
Maximum Number of Items From Sale II

You are given a 2D integer array items, where items[i] = [factori, pricei] represents the ith item. You are also given an integer budget.

There are unlimited copies of each item available for purchase. You may buy any number of copies of any items such that the total cost of the purchased copies is at most budget.

After buying items, you may receive free copies according to the following rules:

Each purchased copy of item i can give you at most one free copy of another item j.
The free item must satisfy i != j and factori divides factorj.
For each ordered pair (i, j), you can receive a free copy of item j from purchases of item i at most once, regardless of how many copies of item i you buy.
The same item j can be received multiple times for free if it is received from purchases of different item types.
Return the maximum total number of item copies you can obtain, including both purchased copies and free copies, while spending at most budget on purchased items.]

https://leetcode.com/problems/maximum-number-of-items-from-sale-ii/description/
*/

public int maximumSaleItems(int[][] items, int budget) {
    Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));
    int maxFactor = 0;
    for (int[] item : items)
        maxFactor = Math.max(maxFactor, item[0]);

    int[] freq = new int[maxFactor + 1];
    for (int[] item : items)
        freq[item[0]]++;

    for (int i = 1; i <= maxFactor; i++)
        if (freq[i] > 0)
            for (int j = i * 2; j <= maxFactor; j += i)
                freq[i] += freq[j];

    int cheapest = items[0][1];
    long remBudget = budget;
    long totalItems = 0;

    // 4. Greedily buy "2-for-1" deals while price < 2 * cheapest
    for (int[] item : items) {
        int factor = item[0];
        int price = item[1];

        if (price > 2L * cheapest) {
            break;
        }

        int freeGain = freq[factor] - 1;
        if (freeGain > 0) {
            long canBuy = Math.min(freeGain, remBudget / price);
            totalItems += canBuy * 2;
            remBudget -= canBuy * price;
        }
    }

    // 5. Spend any leftover budget on the cheapest single items
    totalItems += remBudget / cheapest;

    return (int)totalItems;
}

void main() {
    int[][] items = new int[][]{{1, 6}, {2, 4}, {3, 5}};
    int budget = 19;
    IO.println(maximumSaleItems(items, budget));
}