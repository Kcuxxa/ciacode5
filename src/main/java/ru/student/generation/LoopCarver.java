package ru.student.generation;

import ru.student.model.Maze;
import ru.student.model.Position;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class LoopCarver {

    private final Random random;
    public LoopCarver() {
        random = new Random();
    }
    public void addLoops(Maze maze, int wallCount) {
        if (wallCount < 0) {
            throw new IllegalArgumentException(
                    "Количество удаляемых стен не может быть отрицательным"
            );
        }

        List<Position> walls = new ArrayList<>();
        // Ищем вертикальные стены между двумя проходами.
        for (int row = 1; row < maze.getRows() - 1; row += 2) {
            for (int col = 2; col < maze.getCols() - 1; col += 2) {
                if (maze.getCell(row, col).isWall()
                        && !maze.getCell(row, col - 1).isWall()
                        && !maze.getCell(row, col + 1).isWall()) {

                    walls.add(new Position(row, col));
                }
            }
        }
        // Ищем горизонтальные стены между двумя проходами.
        for (int row = 2; row < maze.getRows() - 1; row += 2) {
            for (int col = 1; col < maze.getCols() - 1; col += 2) {
                if (maze.getCell(row, col).isWall()
                        && !maze.getCell(row - 1, col).isWall()
                        && !maze.getCell(row + 1, col).isWall()) {

                    walls.add(new Position(row, col));
                }
            }
        }
        // Перемешиваем найденные стены.
        Collections.shuffle(walls, random);
        // Удаляем указанное количество стен.
        int count = Math.min(wallCount, walls.size());

        for (int i = 0; i < count; i++) {
            Position position = walls.get(i);
            maze.setWall(
                    position.getRow(),
                    position.getCol(),
                    false
            );
        }
    }
}
