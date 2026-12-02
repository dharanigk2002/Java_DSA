/*
Bag of Tokens

You start with an initial power of power, an initial score of 0, and a bag of tokens given as an integer array tokens, where each tokens[i] denotes the value of tokeni.

Your goal is to maximize the total score by strategically playing these tokens. In one move, you can play an unplayed token in one of the two ways (but not both for the same token):

Face-up: If your current power is at least tokens[i], you may play tokeni, losing tokens[i] power and gaining 1 score.
Face-down: If your current score is at least 1, you may play tokeni, gaining tokens[i] power and losing 1 score.
Return the maximum possible score you can achieve after playing any number of tokens.

https://leetcode.com/problems/bag-of-tokens/description/
*/

public int bagOfTokensScore(int[] tokens, int power) {
    int score=0, n=tokens.length, max=0, i=0;
    int j=n-1;
    Arrays.sort(tokens);
    while(i<=j) {
        if(power>=tokens[i]) {
            power-=tokens[i++];
            score++;
        } else if(score>0) {
            power+=tokens[j--];
            score--;
        } else
            break;
        max=Math.max(max, score);
    }
    return max;
}

void main() {
    int[] tokens = new int[]{100, 200, 300, 400};
    int power = 200;
    IO.println(bagOfTokensScore(tokens, power));
}