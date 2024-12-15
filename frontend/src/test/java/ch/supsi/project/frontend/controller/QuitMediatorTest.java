package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.dto.AlertDTO;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.view.AlertView;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class QuitMediatorTest {

    private ImageEditor mockHandler;
    private Stage mockParentStage;
    private LocalizationController mockLocalizationController;

    @BeforeEach
    public void setUp() {
        mockHandler = mock(ImageEditor.class);
        mockParentStage = mock(Stage.class);
        mockLocalizationController = mock(LocalizationController.class);
    }

    @Test
    public void constructorWithNullHandler() {
        QuitMediator mediator = new QuitMediator(null);
        assertNotNull(mediator);
        assertNull(mediator.handler);
    }

    @Test
    public void constructorWithValidHandler() {
        QuitMediator mediator = new QuitMediator(mockHandler);
        assertNotNull(mediator);
        assertEquals(mockHandler, mediator.handler);
    }

    @Test
    public void factoryMethodWithNullHandler() {
        InstantiationException exception = assertThrows(
                InstantiationException.class,
                () -> QuitMediator.create(null)
        );
        assertEquals("controller handler cannot be null!", exception.getMessage());
    }

    @Test
    public void factoryMethodWithValidHandler() throws InstantiationException {
        QuitMediator mediator = QuitMediator.create(mockHandler);
        assertNotNull(mediator);
        assertEquals(mockHandler, mediator.handler);
    }

    @Test
    public void quit_withConfirmationAndUserCancels() {
        when(mockHandler.isInProgress()).thenReturn(true);
        QuitMediator mediator = new QuitMediator(mockHandler);
        mediator.localizationController = mockLocalizationController;
        mediator.parentStage = mockParentStage;

        when(mockLocalizationController.localize(anyString())).thenReturn("Localized Text");

        try (MockedStatic<AlertView> alertViewMockedStatic = Mockito.mockStatic(AlertView.class)) {
            alertViewMockedStatic.when(() -> AlertView.show(any(AlertDTO.class))).thenReturn(false);

            mediator.quit();

            alertViewMockedStatic.verify(() -> AlertView.show(any(AlertDTO.class)), times(1));
            verify(mockHandler, never()).setInProgress(false);
            verify(mockParentStage, never()).close();
        }
    }

    @Test
    public void quit_withConfirmationAndUserConfirms() {
        when(mockHandler.isInProgress()).thenReturn(true);
        QuitMediator mediator = new QuitMediator(mockHandler);
        mediator.localizationController = mockLocalizationController;
        mediator.parentStage = mockParentStage;

        when(mockLocalizationController.localize(anyString())).thenReturn("Localized Text");

        try (MockedStatic<AlertView> alertViewMockedStatic = Mockito.mockStatic(AlertView.class)) {
            alertViewMockedStatic.when(() -> AlertView.show(any(AlertDTO.class))).thenReturn(true);

            mediator.quit();

            alertViewMockedStatic.verify(() -> AlertView.show(any(AlertDTO.class)), times(1));
            verify(mockHandler).setInProgress(false);
            verify(mockParentStage).close();
        }
    }

    @Test
    public void quit_withoutConfirmation() {
        when(mockHandler.isInProgress()).thenReturn(false);
        QuitMediator mediator = new QuitMediator(mockHandler);
        mediator.parentStage = mockParentStage;

        mediator.quit();
        verify(mockHandler).setInProgress(false);
        verify(mockParentStage).close();
    }
}
