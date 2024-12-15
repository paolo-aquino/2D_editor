package ch.supsi.project.frontend.view;

import ch.supsi.project.frontend.dto.AlertDTO;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.control.Alert;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AlertViewTest {

    @BeforeAll
    public static void setup() {
        JFXPanel fxPanel = new JFXPanel();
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
}