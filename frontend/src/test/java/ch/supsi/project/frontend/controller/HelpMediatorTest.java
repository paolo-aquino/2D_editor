package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.dto.AlertDTO;
import ch.supsi.project.frontend.view.AlertView;
import javafx.scene.control.Alert;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HelpMediatorTest {

    @Test
    public void showHelp() {
        LocalizationController mockLocalizationController = Mockito.mock(LocalizationController.class);
        Mockito.when(mockLocalizationController.localize("ui.help.help")).thenReturn("Help");
        Mockito.when(mockLocalizationController.localize("user.message.welcome")).thenReturn("Welcome");
        Mockito.when(mockLocalizationController.localize("ui.help.content")).thenReturn("This is the help content.");

        HelpMediator mediator = new HelpMediator();
        mediator.localizationController = mockLocalizationController;

        try (MockedStatic<AlertView> alertViewMockedStatic = Mockito.mockStatic(AlertView.class)) {
            mediator.showHelp();

            ArgumentCaptor<AlertDTO> alertCaptor = ArgumentCaptor.forClass(AlertDTO.class);
            alertViewMockedStatic.verify(() -> AlertView.show(alertCaptor.capture()), Mockito.times(1));

            AlertDTO capturedAlert = alertCaptor.getValue();
            assertEquals(Alert.AlertType.NONE, capturedAlert.type());
            assertEquals("Help", capturedAlert.title());
            assertEquals("Welcome", capturedAlert.header());
            assertEquals("This is the help content.", capturedAlert.content());
        }
    }
}
