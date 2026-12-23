/*
Minimum Number of Food Buckets to Feed the Hamsters

You are given a 0-indexed string hamsters where hamsters[i] is either:

'H' indicating that there is a hamster at index i, or
'.' indicating that index i is empty.
You will add some number of food buckets at the empty indices in order to feed the hamsters. A hamster can be fed if there is at least one food bucket to its left or to its right. More formally, a hamster at index i can be fed if you place a food bucket at index i - 1 and/or at index i + 1.

Return the minimum number of food buckets you should place at empty indices to feed all the hamsters or -1 if it is impossible to feed all of them.

https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/description/
*/

public int minimumBuckets(String s) {
    int n=s.length();
    int i=0, food=0;
    while(i<n) {
        if(s.charAt(i)=='H') {
            if(i+1<n && s.charAt(i+1)=='.') {
                food++;
                i+=3;
            } else if(i>0 && s.charAt(i-1)=='.') {
                food++;
                i++;
            } else
                return -1;
        } else
            i++;
    }
    return food;
}

void main() {
    String hamsters = ".H.H.";
    IO.println(minimumBuckets(hamsters));
}
