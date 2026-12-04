/*
Least Number of Unique Integers after K Removals

Given an array of integers arr and an integer k. Find the least number of unique integers after removing exactly k elements.

https://leetcode.com/problems/least-number-of-unique-integers-after-k-removals/description/
*/

public int findLeastNumOfUniqueInts(int[] arr, int k) {
    int n=arr.length;
    Map<Integer, Integer> map=new HashMap();
    for(int num:arr)
        map.put(num, map.getOrDefault(num, 0)+1);
    int[] freq=new int[n+1];
    for(int val:map.values())
        freq[val]++;
    int count=0, i=1;
    while(i<=n)
        if(freq[i]==0) {
            i++;
            continue;
        }
        else if(i==1) {
            count+=Math.min(k, freq[i]);
            k-=freq[i++];
        }
        else if(k>=i) {
            k-=i;
            freq[i]--;
            if(freq[i]==0)
                i++;
            count++;
        } else
            break;
    return map.size()-count;
}

void main() {
    int[] arr = new int[]{4, 3, 1, 1, 3, 3, 2};
    int k = 3;
    IO.println(findLeastNumOfUniqueInts(arr, k));
}