/*
Longest Palindrome by Concatenating Two Letter Words

You are given an array of strings words. Each element of words consists of two lowercase English letters.

Create the longest possible palindrome by selecting some elements from words and concatenating them in any order. Each element can be selected at most once.

Return the length of the longest palindrome that you can create. If it is impossible to create any palindrome, return 0.

A palindrome is a string that reads the same forward and backward.

https://leetcode.com/problems/longest-palindrome-by-concatenating-two-letter-words/description/
*/

public int longestPalindrome(String[] words) {
    Map<String, Integer> map=new HashMap<>();
    for(String w:words)
        map.put(w, map.getOrDefault(w, 0)+1);
    int result=0;
    boolean centre=false;
    for(String w:words) {
        String reverse= String.valueOf(w.charAt(1)) + w.charAt(0);
        if(w.equals(reverse)) {
            int count=map.getOrDefault(w, 0);
            if(count>1) {
                result+=4;
                map.put(w, count-2);
            } else if(count==1 && !centre) {
                centre=true;
                result+=2;
                map.put(w, 0);
            }
        } else {
            int cnt1=map.get(w), cnt2=map.getOrDefault(reverse, 0);
            if(cnt1>0 && cnt2>0) {
                result+=4;
                map.put(reverse, cnt2-1);
                map.put(w, cnt1-1);
            }
        }
    }
    return result;
}

void main() {
    String[] words = new String[]{"ab", "ty", "yt", "lc", "cl", "ab"};
    IO.println(longestPalindrome(words));
}