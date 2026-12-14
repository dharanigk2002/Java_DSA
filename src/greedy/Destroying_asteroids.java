/*
Destroying Asteroids

You are given an integer mass, which represents the original mass of a planet. You are further given an integer array asteroids, where asteroids[i] is the mass of the ith asteroid.

You can arrange for the planet to collide with the asteroids in any arbitrary order. If the mass of the planet is greater than or equal to the mass of the asteroid, the asteroid is destroyed and the planet gains the mass of the asteroid. Otherwise, the planet is destroyed.

Return true if all asteroids can be destroyed. Otherwise, return false.

https://leetcode.com/problems/destroying-asteroids/description/
*/

public boolean asteroidsDestroyed(int mass, int[] asteroids) {
    Arrays.sort(asteroids);
    int i=0, n=asteroids.length;
    while(i<n)
        if(mass>=1_000_00)
            return true;
        else if(mass<asteroids[i])
            return false;
        else
            mass+=asteroids[i++];
    return true;
}

void main() {
    int mass = 10;
    int[] asteroids = new int[]{3, 9, 19, 5, 21};
    IO.println(asteroidsDestroyed(mass, asteroids));
}