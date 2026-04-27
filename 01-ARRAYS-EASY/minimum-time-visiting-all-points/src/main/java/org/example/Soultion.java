package org.example;
// problem link : https://leetcode.com/problems/minimum-time-visiting-all-points/
class Solution {
    public int minTimeToVisitAllPoints(int[][] points) {
        int res = 0 ;

        for (int i = 0, j=0 ; i < points.length-1 ; i++) {
            int first = points[i][j];
            int second = points[i][j+1];

            int third = points[i+1][j];
            int forth = points[i+1][j+1];
            res+=Math.max(Math.abs(first-third),Math.abs(second-forth));
        }
        return res;
    }
    void main() {
        int[][] points = {{1, 1}, {3, 4}, {-1, 0}};
        System.out.println(minTimeToVisitAllPoints(points));
    }
}