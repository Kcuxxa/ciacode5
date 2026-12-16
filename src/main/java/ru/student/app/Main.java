package ru.student.app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import ru.student.generation.PrimMazeGenerator;
import ru.student.model.Maze;
import ru.student.ui.MazeView;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        PrimMazeGenerator generator = new PrimMazeGenerator();
        Maze maze = generator.generate(15, 20);

        MazeView mazeView = new MazeView(maze);

        Label title = new Label("Генератор лабиринтов");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        VBox topPanel = new VBox(title);
        topPanel.setAlignment(Pos.CENTER);
        topPanel.setStyle("-fx-padding: 15px;");

        BorderPane root = new BorderPane();
        root.setTop(topPanel);
        root.setCenter(mazeView);

        Scene scene = new Scene(root, 900, 700);

        stage.setTitle("Генератор лабиринтов");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
