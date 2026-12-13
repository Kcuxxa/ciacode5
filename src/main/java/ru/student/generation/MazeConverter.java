package ru.student.generation;

import ru.student.model.Maze;

public class MazeConverter {

    public Maze convert(ThinMaze thinMaze) {
        int rows = thinMaze.getRows();
        int cols = thinMaze.getCols();

        Maze maze = new Maze(rows * 2 + 1, cols * 2 + 1);

        // Открываем основные клетки лабиринта.
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                maze.setWall(row * 2 + 1, col * 2 + 1, false);
            }
        }
        // Открываем проходы между соседними клетками.
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols - 1; col++) {
                if (thinMaze.hasHorizontalPassage(row, col)) {
                    maze.setWall(row * 2 + 1, col * 2 + 2, false);
                }
            }
        }
        for (int row = 0; row < rows - 1; row++) {
            for (int col = 0; col < cols; col++) {
                if (thinMaze.hasVerticalPassage(row, col)) {
                    maze.setWall(row * 2 + 2, col * 2 + 1, false);
                }
            }
        } return maze;
    }
}