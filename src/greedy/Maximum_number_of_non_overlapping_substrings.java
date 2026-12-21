/*
Maximum Number of Non-Overlapping Substrings

Given a string s of lowercase letters, you need to find the maximum number of non-empty substrings of s that meet the following conditions:

The substrings do not overlap, that is for any two substrings s[i..j] and s[x..y], either j < x or i > y is true.
A substring that contains a certain character c must also contain all occurrences of c.
Find the maximum number of substrings that meet the above conditions. If there are multiple solutions with the same number of substrings, return the one with minimum total length. It can be shown that there exists a unique solution of minimum total length.

Notice that you can return the substrings in any order.

https://leetcode.com/problems/maximum-number-of-non-overlapping-substrings/description/
*/

public List<String> maxNumOfSubstrings(String s) {
    int[] start = new int[26];
    int[] end = new int[26];
    int n = s.length();

    Arrays.fill(start, -1);
    Arrays.fill(end, -1);

    for (int i = 0; i < n; i++) {
        int c = s.charAt(i) - 'a';
        if (start[c] == -1) start[c] = i;
        end[c] = i;
    }

    boolean[] isValid = new boolean[26];
    Arrays.fill(isValid, true);

    for (int i = 0; i < 26; i++) {
        if (start[i] == -1) continue;
        for (int j = start[i]; j <= end[i]; j++) {
            int idx = s.charAt(j) - 'a';
            if (start[idx] < start[i]) {
                isValid[i] = false;
                break;
            }
            end[i] = Math.max(end[i], end[idx]);
        }
    }

    List<String> result = new ArrayList<>();
    int lastStart = n;

    for (int i = n - 1; i >= 0; i--) {
        int idx = s.charAt(i) - 'a';
        if (!isValid[idx]) continue;

        // Ensure this substring ends strictly BEFORE the last picked substring starts
        if (i == start[idx] && end[idx] < lastStart) {
            lastStart = i;
            result.add(s.substring(i, end[idx] + 1));
        }
    }

    return result;
}

void main() {
    String s = "adefaddaccc";
    IO.println(maxNumOfSubstrings(s));
}