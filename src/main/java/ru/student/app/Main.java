package ru.student.app;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import ru.student.generation.LoopCarver;
import ru.student.generation.PrimMazeGenerator;
import ru.student.model.Maze;
import ru.student.model.Position;
import ru.student.pathfinding.BidirectionalBFS;
import ru.student.pathfinding.PathFinder;
import ru.student.ui.MazeView;

import java.util.List;//fmlm

public class Main extends Application {

    private final PrimMazeGenerator generator = new PrimMazeGenerator();
    private final LoopCarver loopCarver = new LoopCarver();
    private final PathFinder pathFinder = new BidirectionalBFS();

    private Maze maze;
    private MazeView mazeView;

    private TextField rowsField;
    private TextField colsField;
    private TextField loopsField;
    private Label statusLabel;

    private SelectionMode selectionMode = SelectionMode.WALLS;

    private enum SelectionMode {
        WALLS,
        START,
        END
    }

    @Override
    public void start(Stage stage) {

        maze = generator.generate(15, 20);
        mazeView = new MazeView(maze);

        mazeView.setCellClickHandler(this::handleCellClick);

        Label title = new Label("Генератор лабиринтов");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        rowsField = new TextField("15");
        rowsField.setPrefWidth(55);

        colsField = new TextField("20");
        colsField.setPrefWidth(55);

        loopsField = new TextField("0");
        loopsField.setPrefWidth(55);

        Button generateButton = new Button("Сгенерировать");
        generateButton.setOnAction(event -> generateMaze());

        HBox generationControls = new HBox(
                10,
                new Label("Строки:"),
                rowsField,
                new Label("Столбцы:"),
                colsField,
                new Label("Удалить стен:"),
                loopsField,
                generateButton
        );

        generationControls.setAlignment(Pos.CENTER);

        Button wallsButton = new Button("Редактировать стены");
        Button startButton = new Button("Выбрать начало");
        Button endButton = new Button("Выбрать конец");
        Button findPathButton = new Button("Найти маршрут");

        wallsButton.setOnAction(event -> {
            selectionMode = SelectionMode.WALLS;
            statusLabel.setText("Режим редактирования стен");
        });

        startButton.setOnAction(event -> {
            selectionMode = SelectionMode.START;
            statusLabel.setText("Нажмите на проход, чтобы выбрать начало");
        });

        endButton.setOnAction(event -> {
            selectionMode = SelectionMode.END;
            statusLabel.setText("Нажмите на проход, чтобы выбрать конец");
        });

        findPathButton.setOnAction(event -> findPath());

        HBox selectionControls = new HBox(
                10, wallsButton, startButton, endButton, findPathButton
        );

        selectionControls.setAlignment(Pos.CENTER);

        statusLabel = new Label("Выберите режим работы");

        VBox topPanel = new VBox(
                12,
                title,
                generationControls,
                selectionControls,
                statusLabel
        );

        topPanel.setAlignment(Pos.CENTER);
        topPanel.setPadding(new Insets(15));

        BorderPane root = new BorderPane();
        root.setTop(topPanel);
        root.setCenter(mazeView);
        root.setPadding(new Insets(10));

        Scene scene = new Scene(root, 950, 750);

        stage.setTitle("Генератор лабиринтов");
        stage.setScene(scene);
        stage.show();
    }

    private void generateMaze() {
        try {
            int rows = Integer.parseInt(rowsField.getText());
            int cols = Integer.parseInt(colsField.getText());
            int loops = Integer.parseInt(loopsField.getText());

            if (rows <= 0 || cols <= 0 || loops < 0) {
                statusLabel.setText("Введите положительные размеры и неотрицательное число стен");
                return;
            }

            if (rows > 50 || cols > 50) {
                statusLabel.setText("Максимальный размер — 50 строк и 50 столбцов");
                return;
            }

            maze = generator.generate(rows, cols);
            loopCarver.addLoops(maze, loops);

            mazeView.setMaze(maze);

            selectionMode = SelectionMode.WALLS;
            statusLabel.setText("Новый лабиринт создан. Выберите начало и конец");

        } catch (NumberFormatException exception) {
            statusLabel.setText("Введите целые числа во все поля");
        }
    }

    private void handleCellClick(Position position) {

        if (selectionMode == SelectionMode.WALLS) {
            editWall(position);
            return;
        }

        if (maze.getCell(position).isWall()) {
            statusLabel.setText("Нельзя выбрать стену. Выберите проход");
            return;
        }

        if (selectionMode == SelectionMode.START) {

            if (position.equals(maze.getEnd())) {
                statusLabel.setText("Начало и конец не должны совпадать");
                return;
            }

            maze.setStart(position);
            mazeView.clearPath();
            statusLabel.setText("Начальная клетка выбрана");

        } else if (selectionMode == SelectionMode.END) {

            if (position.equals(maze.getStart())) {
                statusLabel.setText("Начало и конец не должны совпадать");
                return;
            }

            maze.setEnd(position);
            mazeView.clearPath();
            statusLabel.setText("Конечная клетка выбрана");
        }

        mazeView.drawMaze();
    }

    private void editWall(Position position) {

        if (position.equals(maze.getStart())
                || position.equals(maze.getEnd())) {
            statusLabel.setText("Нельзя изменить клетку начала или конца");
            return;
        }

        boolean currentlyWall = maze.getCell(position).isWall();

        if (!currentlyWall && (
                position.getRow() == 0
                        || position.getCol() == 0
                        || position.getRow() == maze.getRows() - 1
                        || position.getCol() == maze.getCols() - 1
        )) {
            statusLabel.setText("Внешнюю границу лабиринта менять нельзя");
            return;
        }

        maze.setWall(
                position.getRow(),
                position.getCol(),
                !currentlyWall
        );

        mazeView.clearPath();

        statusLabel.setText(
                currentlyWall ? "Стена удалена" : "Стена добавлена"
        );
    }

    private void findPath() {

        if (maze.getStart() == null || maze.getEnd() == null) {
            statusLabel.setText("Сначала выберите начало и конец");
            return;
        }

        List<Position> path = pathFinder.findPath(
                maze,
                maze.getStart(),
                maze.getEnd()
        );

        if (path.isEmpty()) {
            mazeView.clearPath();
            statusLabel.setText("Путь не найден");
        } else {
            mazeView.setPath(path);
            statusLabel.setText(
                    "Маршрут найден! Длина маршрута: " + (path.size() - 1)
            );
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
