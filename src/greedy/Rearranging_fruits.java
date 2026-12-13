/*
Rearranging Fruits

You have two fruit baskets containing n fruits each. You are given two 0-indexed integer arrays basket1 and basket2 representing the cost of fruit in each basket. You want to make both baskets equal. To do so, you can use the following operation as many times as you want:

Choose two indices i and j, and swap the ith fruit of basket1 with the jth fruit of basket2.
The cost of the swap is min(basket1[i], basket2[j]).
Two baskets are considered equal if sorting them according to the fruit cost makes them exactly the same baskets.

Return the minimum cost to make both the baskets equal or -1 if impossible.

https://leetcode.com/problems/rearranging-fruits/description/
*/

public long minCost(int[] basket1, int[] basket2) {
    Map<Integer, Integer> map=new HashMap();
    long min=Integer.MAX_VALUE;
    for(int n=basket1.length, i=0;i<n;i++) {
        map.put(basket1[i], map.getOrDefault(basket1[i], 0)+1);
        map.put(basket2[i], map.getOrDefault(basket2[i], 0)-1);
        min=Math.min(min, Math.min(basket1[i], basket2[i]));
    }
    List<Integer> list=new ArrayList();
    for(Map.Entry<Integer, Integer> entry:map.entrySet()) {
        int key=entry.getKey(), val=Math.abs(entry.getValue());
        if(val==0) continue;
        if(val%2!=0)
            return -1;
        for(int i=0;i<val/2;i++)
            list.add(key);
    }
    Collections.sort(list);
    long result=0;
    for(int i=list.size()/2-1;i>=0;i--)
        result+=Math.min(list.get(i), 2*min);
    return result;
}

void main() {
    int[] basket1 = new int[]{4, 2, 2, 2};
    int[] basket2 = new int[]{1, 4, 1, 2};
    IO.println(minCost(basket1, basket2));
}