/*
Cinema Seat Allocation

A cinema has n rows of seats, numbered from 1 to n. Each row has 10 seats, numbered from 1 to 10.

You are given a 2D integer array reservedSeats, where reservedSeats[i] = [rowi, seati] means that seat seati in row rowi is already reserved.

A four-person group must be assigned to four seats in the same row. The group can be seated in one of the following seat blocks:

seats 2, 3, 4, 5
seats 4, 5, 6, 7
seats 6, 7, 8, 9
A block can be used only if none of its seats are reserved. Each seat can be assigned to at most one group.

Return an integer denoting the maximum number of four-person groups that can be assigned.
*/

private boolean isAvailable(int bitmap, int n) {
    return ((1<<n)&bitmap)==0;
}

public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
    Map<Integer, Integer> map=new HashMap();
    for(int[] seat:reservedSeats)
        map.put(seat[0], map.getOrDefault(seat[0], 0)|(1<<seat[1]));
    int totalSeats=(n-map.size())*2;
    for(int bitmap:map.values()) {
        boolean groupA=isAvailable(bitmap, 2) && isAvailable(bitmap, 3) && isAvailable(bitmap, 4) && isAvailable(bitmap, 5);
        boolean groupB=isAvailable(bitmap, 4) && isAvailable(bitmap, 5) && isAvailable(bitmap, 6) && isAvailable(bitmap, 7);
        boolean groupC=isAvailable(bitmap, 6) && isAvailable(bitmap, 7) && isAvailable(bitmap, 8) && isAvailable(bitmap, 9);
        if(groupA && groupC)
            totalSeats+=2;
        else if(groupA || groupB || groupC)
            totalSeats++;
    }
    return totalSeats;
}

void main() {
    int n = 3;
    int[][] reservedSeats = new int[][]{{1, 2}, {1, 3}, {1, 8}, {2, 6}, {3, 1}, {3, 10}};
    IO.println(maxNumberOfFamilies(n, reservedSeats));
}