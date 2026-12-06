/*
Maximum Average Pass Ratio

There is a school that has classes of students and each class will be having a final exam. You are given a 2D integer array classes, where classes[i] = [passi, totali]. You know beforehand that in the ith class, there are totali total students, but only passi number of students will pass the exam.

You are also given an integer extraStudents. There are another extraStudents brilliant students that are guaranteed to pass the exam of any class they are assigned to. You want to assign each of the extraStudents students to a class in a way that maximizes the average pass ratio across all the classes.

The pass ratio of a class is equal to the number of students of the class that will pass the exam divided by the total number of students of the class. The average pass ratio is the sum of pass ratios of all the classes divided by the number of the classes.

Return the maximum possible average pass ratio after assigning the extraStudents students. Answers within 10-5 of the actual answer will be accepted.

https://leetcode.com/problems/maximum-average-pass-ratio/description/
*/

public double maxAverageRatio(int[][] classes, int extraStudents) {
    PriorityQueue<double[]> maxHeap = new PriorityQueue<>(
            (a, b) -> Double.compare(b[0], a[0])
    );

    for (int[] c : classes) {
        double pass = c[0];
        double total = c[1];
        maxHeap.offer(new double[]{calcGain(pass, total), pass, total});
    }

    while (extraStudents-- > 0) {
        double[] top = maxHeap.poll();
        double pass = top[1] + 1;
        double total = top[2] + 1;
        top[0] = calcGain(pass, total);
        top[1] = pass;
        top[2] = total;
        maxHeap.offer(top);
    }

    double totalRatio = 0;
    while (!maxHeap.isEmpty()) {
        double[] c = maxHeap.poll();
        totalRatio += c[1] / c[2];
    }

    return totalRatio / classes.length;
}

private double calcGain(double pass, double total) {
    return (pass + 1) / (total + 1) - (pass / total);
}

void main() {
    int[][] classes = {{2,4},{3,9},{4,5},{2,10}};
    int extraStudents = 4;
    IO.println(maxAverageRatio(classes, extraStudents));
}