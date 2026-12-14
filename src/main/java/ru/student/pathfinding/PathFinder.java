package ru.student.pathfinding;

import ru.student.model.Maze;
import ru.student.model.Position;
import java.util.List;

public interface PathFinder {

    List<Position> findPath(
            Maze maze,
            Position start,
            Position end
    );
}