package scripts;

import java.util.*;

public class MatrixDistanceMap {

    static class Point {
        int row, col;

        Point(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    static int[][] directions = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    }; // up, down, left, right

    public static int[][] computeDistances(int[][] matrix, int startRow, int startCol) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] distances = new int[rows][cols];
        for (int[] row : distances)
            Arrays.fill(row, -1); // -1 means unreachable

        boolean[][] visited = new boolean[rows][cols];
        Queue<Point> queue = new LinkedList<>();

        queue.add(new Point(startRow, startCol));
        if(startRow < visited.length && startCol < visited[0].length)
            visited[startRow][startCol] = true;
        distances[startRow][startCol] = 0;

        while (!queue.isEmpty()) {
            Point current = queue.poll();
            int curDist = distances[current.row][current.col];

            for (int[] dir : directions) {
                int newRow = current.row + dir[0];
                int newCol = current.col + dir[1];

                if (newRow >= 0 && newRow < rows &&
                        newCol >= 0 && newCol < cols &&
                        matrix[newRow][newCol] == 0 &&
                        !visited[newRow][newCol]) {

                    visited[newRow][newCol] = true;
                    distances[newRow][newCol] = curDist + 1;
                    queue.add(new Point(newRow, newCol));
                }
            }
        }

        return distances;
    }

    public static int[] computeMidMaxDistance(int[][] dist) {

        int maxValue = 0;
        int n = dist.length;
        int m = dist[0].length;
        for(int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++){
                if(dist[i][j] > maxValue) {
                    maxValue = dist[i][j];
                }
            }
        }

        int midValue = maxValue / 2;
        int[] distances = new int[2];
        distances[0] = midValue;
        distances[1] = maxValue;
        return distances;
    }

    public static int[] retrieveAverageRandomDistance(int[][] dist, int midValue, int maxValue) {
        int x = 0, y = 0;
        Random rand = new Random();
        int selectedDistance = rand.nextInt(midValue, maxValue + 1);

        int n = dist.length;
        int m = dist[0].length;
        for(int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++){
                if(dist[i][j] == selectedDistance) {
                    x = j;
                    y = i;
                }
            }
        }

        int[] poz = new int[2];
        poz[0] = y;
        poz[1] = x;
        return poz;
    }

    public static int[] computeFastestPath(int[][] dist, int finalY, int finalX) {
        int[] Dir = new int[2];
        int min = 999;
        while(dist[finalY][finalX] > 0) {
            for (int[] dir : directions) {

                int newRow = finalY + dir[0];
                int newCol = finalX + dir[1];

                if (newRow >= 0 && newRow < dist.length && newCol >= 0 && newCol < dist[0].length) {
                    if (dist[newRow][newCol] != -1 && dist[newRow][newCol] < min) {
                        min = dist[newRow][newCol];
                        finalX = newCol;
                        finalY = newRow;
                        Dir[0] = dir[0];
                        Dir[1] = dir[1];
                        break;
                    }
                }
            }
        }
        Dir[0] = -Dir[0];
        Dir[1] = -Dir[1];
        return Dir;
    }

    public static void displayDist(int[][] dist) {
        for(int i = 0; i < dist.length; i++) {
            for(int j = 0; j < dist[0].length; j++) {
                if(dist[i][j] != -1)
                    System.out.print(dist[i][j] + " ");
                else System.out.print("0 ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n, m;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        int[][] matrix = new int[n][m];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        int startRow = sc.nextInt();
        int startCol = sc.nextInt();

        int[][] dist = MatrixDistanceMap.computeDistances(matrix, startRow, startCol);

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                System.out.print(dist[i][j] + " ");
            }
            System.out.println();
        }

        int finalY = sc.nextInt();
        int finalX = sc.nextInt();

        int[] dir = MatrixDistanceMap.computeFastestPath(dist, finalY, finalX);

        System.out.print(dir[0] + " | " + dir[1]);

    }
}
