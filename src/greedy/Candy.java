/*
Candy

There are n children standing in a line.

Each child is assigned a rating value given in the integer array ratings.

You are giving candies to these children subjected to the following requirements:

Each child must have at least one candy.
Children with a higher rating get more candies than their neighbors.
Return the minimum number of candies you need to have to distribute the candies to the children.

https://leetcode.com/problems/candy/description/
*/

public int candy(int[] ratings) {
    int candies=ratings.length;
    int i=1, n=candies;
    while(i<n) {
        if(ratings[i-1]==ratings[i]) {
            i++;
            continue;
        }
        int peak=0;
        while(i<n && ratings[i-1]<ratings[i]) {
            peak++;
            candies+=peak;
            i++;
        }
        int down=0;
        while(i<n && ratings[i-1]>ratings[i]) {
            down++;
            candies+=down;
            i++;
        }
        candies-=Math.min(peak, down);
    }
    return candies;
}

void main() {
    int[] ratings = new int[]{1, 0, 2};
    IO.println(candy(ratings));
}