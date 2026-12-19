
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class TesJavaFX extends Application {

    @Override
    public void start(Stage stage) {

        Label tulisan = new Label(
            "SITAGAR - JavaFX Berhasil Dijalankan!"
        );

        tulisan.setStyle(
            "-fx-font-size: 22px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #142D46;"
        );

        StackPane root = new StackPane();
        root.getChildren().add(tulisan);

        root.setStyle(
            "-fx-background-color: #F4F7FB;"
        );

        Scene scene = new Scene(root, 600, 350);

        stage.setTitle("SITAGAR - Pengujian JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
