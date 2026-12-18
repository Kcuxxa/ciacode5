package ru.student.model;

public class Maze {

    private final int rows;
    private final int cols;

    private final Cell[][] cells;

    private Position start;
    private Position end;

    public Maze(int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException(
                    "Размеры лабиринта должны быть положительными"
            );
        }

        this.rows = rows;
        this.cols = cols;
        this.cells = new Cell[rows][cols];

        initializeCells();
    }


    private void initializeCells() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                cells[row][col] = new Cell(true);
            }
        }
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public Cell getCell(int row, int col) {
        checkBounds(row, col);
        return cells[row][col];
    }

    public Cell getCell(Position position) {
        return getCell(position.getRow(), position.getCol());
    }

    public void setWall(int row, int col, boolean wall) {
        getCell(row, col).setWall(wall);
    }

    public boolean isInside(int row, int col) {
        return row >= 0 && row < rows
                && col >= 0 && col < cols;
    }

    public boolean isInside(Position position) {
        return isInside(position.getRow(), position.getCol());
    }

    private void checkBounds(int row, int col) {
        if (!isInside(row, col)) {
            throw new IndexOutOfBoundsException(
                    "Координаты находятся за пределами лабиринта"
            );
        }
    }

    public Position getStart() {
        return start;
    }

    public void setStart(Position start) {
        validatePosition(start);
        this.start = start;
    }

    public Position getEnd() {
        return end;
    }

    public void setEnd(Position end) {
        validatePosition(end);
        this.end = end;
    }

    private void validatePosition(Position position) {
        if (position == null || !isInside(position)) {
            throw new IllegalArgumentException(
                    "Некорректная позиция"
            );
        }

        if (getCell(position).isWall()) {
            throw new IllegalArgumentException(
                    "Начальная и конечная позиции должны быть проходами"
            );
        }
    }
}
