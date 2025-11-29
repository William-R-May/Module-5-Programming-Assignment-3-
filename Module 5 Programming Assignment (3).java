import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class SetClockTime extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create a ClockPane (from LiveExample 14.21)
        ClockPane clock = new ClockPane();

        // Text fields for hour, minute, second
        TextField tfHour = new TextField();
        tfHour.setPrefColumnCount(3);
        TextField tfMinute = new TextField();
        tfMinute.setPrefColumnCount(3);
        TextField tfSecond = new TextField();
        tfSecond.setPrefColumnCount(3);

        // Labels
        Label lblHour = new Label("Hour:");
        Label lblMinute = new Label("Minute:");
        Label lblSecond = new Label("Second:");

        // Layout for input fields
        HBox hBox = new HBox(10);
        hBox.getChildren().addAll(lblHour, tfHour, lblMinute, tfMinute, lblSecond, tfSecond);

        // Event handling: update clock when user presses Enter
        tfHour.setOnAction(e -> {
            try {
                int hour = Integer.parseInt(tfHour.getText());
                clock.setHour(hour);
            } catch (NumberFormatException ex) {
                tfHour.clear();
            }
        });

        tfMinute.setOnAction(e -> {
            try {
                int minute = Integer.parseInt(tfMinute.getText());
                clock.setMinute(minute);
            } catch (NumberFormatException ex) {
                tfMinute.clear();
            }
        });

        tfSecond.setOnAction(e -> {
            try {
                int second = Integer.parseInt(tfSecond.getText());
                clock.setSecond(second);
            } catch (NumberFormatException ex) {
                tfSecond.clear();
            }
        });

        // Place clock in center, controls at bottom
        BorderPane pane = new BorderPane();
        pane.setCenter(clock);
        pane.setBottom(hBox);

        Scene scene = new Scene(pane, 400, 400);
        primaryStage.setTitle("Set Clock Time");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
