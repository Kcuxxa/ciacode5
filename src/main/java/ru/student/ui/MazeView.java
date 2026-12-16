package ru.student.ui;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import ru.student.model.Maze;

public class MazeView extends Canvas {
    private Maze maze;

    public MazeView(Maze maze) {
        super(800, 600);
        this.maze = maze;
        drawMaze();
    }

    public void setMaze(Maze maze) {
        this.maze = maze;
        drawMaze();
    }

    public void drawMaze() {
        GraphicsContext gc = getGraphicsContext2D();

        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, getWidth(), getHeight());

        double cellWidth = getWidth() / maze.getCols();
        double cellHeight = getHeight() / maze.getRows();

        for (int row = 0; row < maze.getRows(); row++) {
            for (int col = 0; col < maze.getCols(); col++) {

                if (maze.getCell(row, col).isWall()) {
                    gc.setFill(Color.DARKSLATEGRAY);
                } else {
                    gc.setFill(Color.WHITE);
                }

                gc.fillRect(
                        col * cellWidth,
                        row * cellHeight,
                        cellWidth,
                        cellHeight
                );
            }
        }
    }
}
