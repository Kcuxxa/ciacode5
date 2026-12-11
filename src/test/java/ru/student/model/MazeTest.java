package ru.student.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MazeTest {

    @Test
    void shouldCreateMazeWithCorrectSize() {
        Maze maze = new Maze(10, 15);

        assertEquals(10, maze.getRows());
        assertEquals(15, maze.getCols());
    }

    @Test
    void shouldInitializeAllCellsAsWalls() {
        Maze maze = new Maze(5, 5);

        for (int row = 0; row < maze.getRows(); row++) {
            for (int col = 0; col < maze.getCols(); col++) {
                assertTrue(maze.getCell(row, col).isWall());
            }
        }
    }

    @Test
    void shouldChangeCellState() {
        Maze maze = new Maze(5, 5);

        maze.setWall(2, 3, false);

        assertTrue(maze.getCell(2, 3).isPassage());
    }

    @Test
    void shouldRecognizePositionInsideMaze() {
        Maze maze = new Maze(5, 5);

        assertTrue(maze.isInside(2, 3));
        assertFalse(maze.isInside(7, 3));
        assertFalse(maze.isInside(-1, 2));
    }

    @Test
    void shouldSetStartAndEndPositions() {
        Maze maze = new Maze(5, 5);

        Position start = new Position(1, 1);
        Position end = new Position(3, 3);

        maze.setWall(1, 1, false);
        maze.setWall(3, 3, false);

        maze.setStart(start);
        maze.setEnd(end);

        assertEquals(start, maze.getStart());
        assertEquals(end, maze.getEnd());
    }

    @Test
    void shouldRejectInvalidMazeSize() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Maze(0, 5)
        );
    }

    @Test
    void shouldRejectStartPositionOnWall() {
        Maze maze = new Maze(5, 5);

        Position start = new Position(1, 1);

        assertThrows(
                IllegalArgumentException.class,
                () -> maze.setStart(start)
        );
    }

    @Test
    void shouldRejectPositionOutsideMaze() {
        Maze maze = new Maze(5, 5);

        assertThrows(
                IndexOutOfBoundsException.class,
                () -> maze.getCell(10, 10)
        );
    }
}
