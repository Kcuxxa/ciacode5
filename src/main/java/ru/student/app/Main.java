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
import ru.student.ui.MazeView;

public class Main extends Application {

    private final PrimMazeGenerator generator = new PrimMazeGenerator();
    private final LoopCarver loopCarver = new LoopCarver();

    private MazeView mazeView;

    private TextField rowsField;
    private TextField colsField;
    private TextField loopsField;
    private Label statusLabel;

    @Override
    public void start(Stage stage) {

        Maze maze = generator.generate(15, 20);
        mazeView = new MazeView(maze);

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

        HBox controls = new HBox(
                10,
                new Label("Строки:"),
                rowsField,
                new Label("Столбцы:"),
                colsField,
                new Label("Удалить стен:"),
                loopsField,
                generateButton
        );

        controls.setAlignment(Pos.CENTER);

        statusLabel = new Label("Задайте параметры лабиринта");

        VBox topPanel = new VBox(12, title, controls, statusLabel);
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

            if (rows <= 0 || cols <= 0) {
                statusLabel.setText("Размеры должны быть положительными");
                return;
            }

            if (loops < 0) {
                statusLabel.setText("Количество стен не может быть отрицательным");
                return;
            }

            if (rows > 50 || cols > 50) {
                statusLabel.setText("Максимальный размер — 50 строк и 50 столбцов");
                return;
            }

            Maze maze = generator.generate(rows, cols);
            loopCarver.addLoops(maze, loops);

            mazeView.setMaze(maze);

            statusLabel.setText("Лабиринт успешно сгенерирован");

        } catch (NumberFormatException exception) {
            statusLabel.setText("Введите целые числа во все поля");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
