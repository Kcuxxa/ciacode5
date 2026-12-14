package ru.student.pathfinding;

import ru.student.model.Maze;
import ru.student.model.Position;
import ru.student.structures.LinearProbingHashTable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

public class BidirectionalBFS implements PathFinder {
    private static final int[][] DIRECTIONS = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
    };

    @Override
    public List<Position> findPath(
            Maze maze,
            Position start,
            Position end
    ) {
        if (maze == null || start == null || end == null) {
            return Collections.emptyList();
        }
        if (!maze.isInside(start) || !maze.isInside(end)) {
            return Collections.emptyList();
        }
        if (maze.getCell(start).isWall()
                || maze.getCell(end).isWall()) {
            return Collections.emptyList();
        }
        if (start.equals(end)) {
            return List.of(start);
        }

        Queue<Position> startQueue = new ArrayDeque<>();
        Queue<Position> endQueue = new ArrayDeque<>();

        LinearProbingHashTable<Position, Boolean> visitedFromStart = new LinearProbingHashTable<>();

        LinearProbingHashTable<Position, Boolean> visitedFromEnd = new LinearProbingHashTable<>();

        LinearProbingHashTable<Position, Position> parentFromStart = new LinearProbingHashTable<>();

        LinearProbingHashTable<Position, Position> parentFromEnd = new LinearProbingHashTable<>();

        startQueue.add(start);
        endQueue.add(end);

        visitedFromStart.put(start, true);
        visitedFromEnd.put(end, true);

        Position meetingPoint = null;

        while (!startQueue.isEmpty() && !endQueue.isEmpty()) {
            meetingPoint = expandLevel(
                    maze,
                    startQueue,
                    visitedFromStart,
                    visitedFromEnd,
                    parentFromStart );

            if (meetingPoint != null) {
                break;
            }

            meetingPoint = expandLevel(
                    maze,
                    endQueue,
                    visitedFromEnd,
                    visitedFromStart,
                    parentFromEnd);

            if (meetingPoint != null) {
                break;
            }
        }

        if (meetingPoint == null) {
            return Collections.emptyList();
        }
        return buildPath(
                meetingPoint,
                parentFromStart,
                parentFromEnd);
    }

    private Position expandLevel(
            Maze maze,
            Queue<Position> queue,
            LinearProbingHashTable<Position, Boolean> visited,
            LinearProbingHashTable<Position, Boolean> otherVisited,
            LinearProbingHashTable<Position, Position> parents) {
        int levelSize = queue.size();

        for (int i = 0; i < levelSize; i++) {
            Position current = queue.poll();

            for (int[] direction : DIRECTIONS) {
                int newRow = current.getRow() + direction[0];
                int newCol = current.getCol() + direction[1];

                if (!maze.isInside(newRow, newCol)) {
                    continue;
                }
                Position neighbor = new Position(newRow, newCol);

                if (maze.getCell(neighbor).isWall()) {
                    continue;
                }
                if (visited.containsKey(neighbor)) {
                    continue;
                }

                visited.put(neighbor, true);
                parents.put(neighbor, current);
                queue.add(neighbor);

                if (otherVisited.containsKey(neighbor)) {
                    return neighbor;
                }
            }
        } return null;
    }

    private List<Position> buildPath(
            Position meetingPoint,
            LinearProbingHashTable<Position, Position> parentFromStart,
            LinearProbingHashTable<Position, Position> parentFromEnd) {
        List<Position> path = new ArrayList<>();

        Position current = meetingPoint;

        // Собираем первую часть пути от встречи к началу.
        while (current != null) {
            path.add(current);
            current = parentFromStart.get(current);
        }

        Collections.reverse(path);
        // Добавляем вторую часть пути до конца.
        current = parentFromEnd.get(meetingPoint);

        while (current != null) {
            path.add(current);
            current = parentFromEnd.get(current);
        } return path;
    }
}
