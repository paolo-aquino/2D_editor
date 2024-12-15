package ch.supsi.project.frontend.view;

import ch.supsi.project.frontend.dto.AlertDTO;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AlertViewTest {

    @BeforeAll
    public static void setup() {
        TestApp.initToolkit();
    }

    @Test
    public void testShowNoneAlert() throws Exception {
        AlertDTO alertDTO = new AlertDTO(Alert.AlertType.NONE, "Test Title", "Test Header", "Test Content");

        boolean[] result = new boolean[1];
        Platform.runLater(() -> result[0] = AlertView.show(alertDTO));

        Thread.sleep(1000);

        assertFalse(result[0]);
    }

    @Test
    public void testShowConfirmationAlert() throws Exception {
        AlertDTO alertDTO = new AlertDTO(Alert.AlertType.CONFIRMATION, "Confirmation", "Confirm this action?", "Are you sure?");

        boolean[] result = new boolean[1];
        Platform.runLater(() -> result[0] = AlertView.show(alertDTO));

        Thread.sleep(1000);

        assertFalse(result[0]);
    }

    @Test
    public void testShowErrorAlert() throws Exception {
        AlertDTO alertDTO = new AlertDTO(Alert.AlertType.ERROR, "Error Title", "Error Header", "An error occurred!");

        Platform.runLater(() -> AlertView.show(alertDTO));

        Thread.sleep(1000);
    }

    public static class TestApp extends Application {
        @Override
        public void start(Stage primaryStage) {
        }

        public static void initToolkit() {
            Thread thread = new Thread(() -> Application.launch(TestApp.class));
            thread.setDaemon(true);
            thread.start();

            try {
                Thread.sleep(1000);
            } catch (InterruptedException ignored) {
            }
        }
    }
}