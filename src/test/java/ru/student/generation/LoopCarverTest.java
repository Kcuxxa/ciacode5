package ru.student.generation;

import org.junit.jupiter.api.Test;
import ru.student.model.Maze;

import static org.junit.jupiter.api.Assertions.*;

class LoopCarverTest {

    @Test
    void shouldRemoveRequestedNumberOfWalls() {
        PrimMazeGenerator generator = new PrimMazeGenerator();
        LoopCarver loopCarver = new LoopCarver();

        Maze maze = generator.generate(3, 3);

        int before = countPassages(maze);

        loopCarver.addLoops(maze, 2);

        int after = countPassages(maze);

        assertEquals(2, after - before);
    }

    @Test
    void shouldNotRemoveWallsWhenCountIsZero() {
        PrimMazeGenerator generator = new PrimMazeGenerator();
        LoopCarver loopCarver = new LoopCarver();

        Maze maze = generator.generate(3, 3);

        int before = countPassages(maze);

        loopCarver.addLoops(maze, 0);

        assertEquals(before, countPassages(maze));
    }

    @Test
    void shouldRejectNegativeWallCount() {
        Maze maze = new PrimMazeGenerator().generate(3, 3);
        LoopCarver loopCarver = new LoopCarver();

        assertThrows(
                IllegalArgumentException.class,
                () -> loopCarver.addLoops(maze, -1)
        );
    }

    private int countPassages(Maze maze) {
        int count = 0;

        for (int row = 0; row < maze.getRows(); row++) {
            for (int col = 0; col < maze.getCols(); col++) {
                if (maze.getCell(row, col).isPassage()) {
                    count++;
                }
            }
        }

        return count;
    }
}
