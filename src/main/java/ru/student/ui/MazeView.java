package ru.student.ui;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import ru.student.model.Maze;
import ru.student.model.Position;

import java.util.function.Consumer;

public class MazeView extends Canvas {
    private Maze maze;
    private Consumer<Position> cellClickHandler;

    public MazeView(Maze maze) {
        super(800, 600);
        this.maze = maze;

        setOnMouseClicked(this::handleMouseClick);
        drawMaze();
    }

    public void setMaze(Maze maze) {
        this.maze = maze;
        drawMaze();
    }

    public void setCellClickHandler(Consumer<Position> handler) {
        this.cellClickHandler = handler;
    }

    private void handleMouseClick(MouseEvent event) {
        if (cellClickHandler == null) {
            return;
        }

        double cellWidth = getWidth() / maze.getCols();
        double cellHeight = getHeight() / maze.getRows();

        int col = (int) (event.getX() / cellWidth);
        int row = (int) (event.getY() / cellHeight);

        if (maze.isInside(row, col)) {
            cellClickHandler.accept(new Position(row, col));
        }
    }

    public void drawMaze() {
        GraphicsContext gc = getGraphicsContext2D();

        double cellWidth = getWidth() / maze.getCols();
        double cellHeight = getHeight() / maze.getRows();

        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, getWidth(), getHeight());

        for (int row = 0; row < maze.getRows(); row++) {
            for (int col = 0; col < maze.getCols(); col++) {

                Position position = new Position(row, col);

                if (position.equals(maze.getStart())) {
                    gc.setFill(Color.LIMEGREEN);
                } else if (position.equals(maze.getEnd())) {
                    gc.setFill(Color.TOMATO);
                } else if (maze.getCell(row, col).isWall()) {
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

                gc.setStroke(Color.LIGHTGRAY);
                gc.strokeRect(
                        col * cellWidth,
                        row * cellHeight,
                        cellWidth,
                        cellHeight
                );
            }
        }
    }
}
