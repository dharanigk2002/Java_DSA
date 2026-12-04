/*
Minimum Deletions to Make String K-Special

You are given a string word and an integer k.

We consider word to be k-special if |freq(word[i]) - freq(word[j])| <= k for all indices i and j in the string.

Here, freq(x) denotes the frequency of the character x in word, and |y| denotes the absolute value of y.

Return the minimum number of characters you need to delete to make word k-special.

https://leetcode.com/problems/minimum-deletions-to-make-string-k-special/description/
*/

private Integer[][] dp;
private int solve(int[] freq, int i, int j, int k) {
    if(dp[i][j]!=null)
        return dp[i][j];
    if(i==j || freq[j]-freq[i]<=k)
        return dp[i][j]=0;
    return dp[i][j]=Math.min(freq[i]+solve(freq, i+1, j, k), (freq[j]-freq[i]-k)+solve(freq, i, j-1, k));
}

public int minimumDeletions(String word, int k) {
    int[] freq=new int[26];
    for(char c:word.toCharArray())
        freq[c-97]++;
    Arrays.sort(freq);
    int[] dp=new int[26];
    for(int i=25;i>=0;i--) {
        int[] curr=new int[26];
        for(int j=i+1;j<26;j++) {
            if(freq[j]-freq[i]<=k)
                curr[j]=0;
            else
                curr[j]=Math.min(freq[i]+dp[j], (freq[j]-freq[i]-k)+curr[j-1]);
        }
        dp=curr;
    }
    return dp[25];
}

void main() {
    String word = "dabdcbdcdcd";
    int k = 2;
    IO.println(minimumDeletions(word, k));
}