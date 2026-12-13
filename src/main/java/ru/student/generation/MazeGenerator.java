package ru.student.generation;

import ru.student.model.Maze;

public interface MazeGenerator {

    Maze generate(int rows, int cols);
}
