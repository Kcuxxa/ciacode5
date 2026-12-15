package ru.student.pathfinding;

import org.junit.jupiter.api.Test;
import ru.student.model.Maze;
import ru.student.model.Position;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BidirectionalBFSTest {

    private final BidirectionalBFS pathFinder = new BidirectionalBFS();

    @Test
    void shouldFindPathBetweenTwoPoints() {
        Maze maze = new Maze(5, 5);

        // Создаём небольшой проход.
        maze.setWall(1, 1, false);
        maze.setWall(1, 2, false);
        maze.setWall(1, 3, false);
        maze.setWall(2, 3, false);
        maze.setWall(3, 3, false);

        Position start = new Position(1, 1);
        Position end = new Position(3, 3);

        List<Position> path = pathFinder.findPath(maze, start, end);

        assertFalse(path.isEmpty());
        assertEquals(start, path.get(0));
        assertEquals(end, path.get(path.size() - 1));
        assertEquals(5, path.size());
    }

    @Test
    void shouldReturnEmptyPathWhenNoRouteExists() {
        Maze maze = new Maze(5, 5);

        maze.setWall(1, 1, false);
        maze.setWall(3, 3, false);

        Position start = new Position(1, 1);
        Position end = new Position(3, 3);

        List<Position> path = pathFinder.findPath(maze, start, end);

        assertTrue(path.isEmpty());
    }

    @Test
    void shouldReturnOneCellWhenStartEqualsEnd() {
        Maze maze = new Maze(3, 3);
        maze.setWall(1, 1, false);

        Position start = new Position(1, 1);

        List<Position> path = pathFinder.findPath(maze, start, start);

        assertEquals(1, path.size());
        assertEquals(start, path.get(0));
    }
}