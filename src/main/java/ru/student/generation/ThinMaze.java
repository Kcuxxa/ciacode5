package ru.student.generation;

public class ThinMaze {

    private final int rows;
    private final int cols;

    private final boolean[][] visited;
    private final boolean[][] horizontalPassages;
    private final boolean[][] verticalPassages;

    public ThinMaze(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;

        visited = new boolean[rows][cols];

        horizontalPassages = new boolean[rows][Math.max(0, cols - 1)];
        verticalPassages = new boolean[Math.max(0, rows - 1)][cols];
    }

    public int getRows() {
        return rows;
    }
    public int getCols() {
        return cols;
    }
    public boolean isVisited(int row, int col) {
        return visited[row][col];
    }
    public void setVisited(int row, int col) {
        visited[row][col] = true;
    }
    public void openHorizontalPassage(int row, int col) {
        horizontalPassages[row][col] = true;
    }
    public void openVerticalPassage(int row, int col) {
        verticalPassages[row][col] = true;
    }
    public boolean hasHorizontalPassage(int row, int col) {
        return horizontalPassages[row][col];
    }
    public boolean hasVerticalPassage(int row, int col) {
        return verticalPassages[row][col];
    }
}