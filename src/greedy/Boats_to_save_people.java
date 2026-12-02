/*
Boats to Save People

You are given an array people where people[i] is the weight of the ith person, and an infinite number of boats where each boat can carry a maximum weight of limit. Each boat carries at most two people at the same time, provided the sum of the weight of those people is at most limit.

Return the minimum number of boats to carry every given person.

https://leetcode.com/problems/boats-to-save-people/description/
*/
public int numRescueBoats(int[] people, int limit) {
    int boats=0, n=people.length;
    int left=0, right=n-1;
    Arrays.sort(people);
    while(left<=right) {
        if(people[left]+people[right]<=limit)
            left++;
        right--;
        boats++;
    }
    return boats;
}

void main() {
    int[] people = new int[]{3, 2, 2, 1};
    int limit = 3;
    IO.println(numRescueBoats(people, limit));
}