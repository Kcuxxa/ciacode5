package ru.student.generation;

import ru.student.model.Maze;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PrimMazeGenerator implements MazeGenerator {

    private final Random random;
    private final MazeConverter converter;

    public PrimMazeGenerator() {
        random = new Random();
        converter = new MazeConverter();
    }

    @Override
    public Maze generate(int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException(
                    "Размеры лабиринта должны быть положительными"
            );
        }
        ThinMaze thinMaze = new ThinMaze(rows, cols);
        List<Wall> walls = new ArrayList<>();

        // Выбираем случайную начальную клетку.
        int startRow = random.nextInt(rows);
        int startCol = random.nextInt(cols);
        thinMaze.setVisited(startRow, startCol);

        // Добавляем стены вокруг начальной клетки.
        addWalls(startRow, startCol, rows, cols, thinMaze, walls);

        // Пока остаются стены, продолжаем строить лабиринт.
        while (!walls.isEmpty()) {
            int index = random.nextInt(walls.size());
            Wall wall = walls.remove(index);

            int row = wall.toRow;
            int col = wall.toCol;

            // Если клетка уже посещена, пропускаем эту стену.
            if (thinMaze.isVisited(row, col)) {
                continue;
            }
            // Открываем проход между клетками.
            if (wall.fromRow == wall.toRow) {
                thinMaze.openHorizontalPassage(
                        wall.fromRow,
                        Math.min(wall.fromCol, wall.toCol)
                );
            } else {
                thinMaze.openVerticalPassage(
                        Math.min(wall.fromRow, wall.toRow),
                        wall.fromCol
                );
            }
            // Помечаем новую клетку посещённой.
            thinMaze.setVisited(row, col);
            // Добавляем стены вокруг новой клетки.
            addWalls(row, col, rows, cols, thinMaze, walls);
        }
        // Преобразуем тонкий лабиринт в толстостенный.
        return converter.convert(thinMaze);
    }

    private void addWalls(
            int row,
            int col,
            int rows,
            int cols,
            ThinMaze maze,
            List<Wall> walls
    ) {
        // Соседняя клетка сверху.
        if (row > 0 && !maze.isVisited(row - 1, col)) {
            walls.add(new Wall(row, col, row - 1, col));
        }
        // Соседняя клетка снизу.
        if (row < rows - 1 && !maze.isVisited(row + 1, col)) {
            walls.add(new Wall(row, col, row + 1, col));
        }
        // Соседняя клетка слева.
        if (col > 0 && !maze.isVisited(row, col - 1)) {
            walls.add(new Wall(row, col, row, col - 1));
        }
        // Соседняя клетка справа.
        if (col < cols - 1 && !maze.isVisited(row, col + 1)) {
            walls.add(new Wall(row, col, row, col + 1));
        }
    }

    private static class Wall {

        private final int fromRow;
        private final int fromCol;
        private final int toRow;
        private final int toCol;

        public Wall(int fromRow, int fromCol, int toRow, int toCol) {
            this.fromRow = fromRow;
            this.fromCol = fromCol;
            this.toRow = toRow;
            this.toCol = toCol;
        }
    }
}