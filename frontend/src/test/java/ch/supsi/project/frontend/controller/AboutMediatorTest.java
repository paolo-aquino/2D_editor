package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.dto.AlertDTO;
import ch.supsi.project.frontend.model.PropertiesHandler;
import ch.supsi.project.frontend.view.AlertView;
import javafx.scene.control.Alert;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import static org.mockito.Mockito.mockStatic;

public class AboutMediatorTest {

    @Test
    public void constructor0() {
        AboutMediator mediator = new AboutMediator(null);
        Assertions.assertNotNull(mediator);
        Assertions.assertNull(mediator.handler);
    }

    @Test
    public void constructor1() {
        PropertiesHandler mockHandler = Mockito.mock(PropertiesHandler.class);

        AboutMediator mediator = new AboutMediator(mockHandler);
        Assertions.assertNotNull(mediator);
        Assertions.assertEquals(mockHandler, mediator.handler);
    }

    @Test
    public void create0() {
        InstantiationException exception = Assertions.assertThrows(InstantiationException.class, () -> {
            AboutMediator.create(null);
        });

        Assertions.assertEquals("controller handler cannot be null!", exception.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        PropertiesHandler mockHandler = Mockito.mock(PropertiesHandler.class);

        AboutMediator mediator = AboutMediator.create(mockHandler);
        Assertions.assertNotNull(mediator);
        Assertions.assertEquals(mockHandler, mediator.handler);
    }

    @Test
    public void showAbout() {
        PropertiesHandler mockHandler = Mockito.mock(PropertiesHandler.class);
        Mockito.when(mockHandler.getAppName()).thenReturn("Test App");
        Mockito.when(mockHandler.getAppVersion()).thenReturn("1.0.0");
        Mockito.when(mockHandler.getAppBuildTime()).thenReturn("2024-01-01");
        Mockito.when(mockHandler.getAppDevelopers()).thenReturn("Paolo Aquino, Alex Petralli");

        LocalizationController mockLocalizationController = Mockito.mock(LocalizationController.class);
        Mockito.when(mockLocalizationController.localize("ui.help.about")).thenReturn("About");
        Mockito.when(mockLocalizationController.localize("user.message.welcome")).thenReturn("Welcome");

        AboutMediator mediator = new AboutMediator(mockHandler);
        mediator.localizationController = mockLocalizationController;

        try (MockedStatic<AlertView> alertViewMockedStatic = mockStatic(AlertView.class)) {
            mediator.showAbout();

            ArgumentCaptor<AlertDTO> captor = ArgumentCaptor.forClass(AlertDTO.class);
            alertViewMockedStatic.verify(() -> AlertView.show(captor.capture()), Mockito.times(1));

            AlertDTO capturedAlert = captor.getValue();
            Assertions.assertEquals(Alert.AlertType.NONE, capturedAlert.type());
            Assertions.assertEquals("About", capturedAlert.title());
            Assertions.assertEquals("Welcome", capturedAlert.header());
            Assertions.assertTrue(capturedAlert.content().contains("Name: Test App"));
            Assertions.assertTrue(capturedAlert.content().contains("Version: 1.0.0"));
            Assertions.assertTrue(capturedAlert.content().contains("Build Time: 2024-01-01"));
            Assertions.assertTrue(capturedAlert.content().contains("Developers: Paolo Aquino, Alex Petralli"));
        }
    }
}