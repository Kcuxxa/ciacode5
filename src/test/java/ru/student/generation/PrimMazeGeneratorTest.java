package ru.student.generation;

import org.junit.jupiter.api.Test;
import ru.student.model.Maze;

import static org.junit.jupiter.api.Assertions.*;

class PrimMazeGeneratorTest {

    private final PrimMazeGenerator generator = new PrimMazeGenerator();

    @Test
    void shouldGenerateMazeWithCorrectSize() {
        Maze maze = generator.generate(5, 7);

        assertEquals(11, maze.getRows());
        assertEquals(15, maze.getCols());
    }

    @Test
    void shouldGenerateMazeWithPassages() {
        Maze maze = generator.generate(4, 4);

        int passages = 0;

        for (int row = 0; row < maze.getRows(); row++) {
            for (int col = 0; col < maze.getCols(); col++) {
                if (maze.getCell(row, col).isPassage()) {
                    passages++;
                }
            }
        }

        // Для идеального лабиринта число проходов равно 2 * N - 1.
        assertEquals(2 * 4 * 4 - 1, passages);
    }

    @Test
    void shouldKeepOuterBorderAsWalls() {
        Maze maze = generator.generate(5, 5);

        for (int col = 0; col < maze.getCols(); col++) {
            assertTrue(maze.getCell(0, col).isWall());
            assertTrue(maze.getCell(maze.getRows() - 1, col).isWall());
        }

        for (int row = 0; row < maze.getRows(); row++) {
            assertTrue(maze.getCell(row, 0).isWall());
            assertTrue(maze.getCell(row, maze.getCols() - 1).isWall());
        }
    }

    @Test
    void shouldRejectIncorrectSize() {
        assertThrows(
                IllegalArgumentException.class,
                () -> generator.generate(0, 5)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> generator.generate(5, -1)
        );
    }
}
