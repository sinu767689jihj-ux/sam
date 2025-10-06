
import javaFX.application.Application;
import javaFX.scene.Scene;
import javafx.scene.control.*;
import javaFx.scene.layout.*;
import javaFx.stage.Stage;
import javaFx.scene.image.*;
import java.io.*;

public class Java_LabeImage extends Application {
    @Override
    public void start(Stage s) throws Exception {
        s.setTitle("Creating Label with Image");

        // Load image (make sure path and extension are correct, e.g., .jpg or .png)
        FileInputStream input = new FileInputStream("E:\\aits_tpt.jpg");
        Image image = new Image(input);
        ImageView imageView = new ImageView(image);

        // Create label with text and image
        Label label = new Label("AITS_TIRUPATI", imageView);

        // Layout
        StackPane root = new StackPane();
        root.getChildren().add(label);

        // Scene
        Scene scene = new Scene(root, 500, 500);
        s.setScene(scene);
        s.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}