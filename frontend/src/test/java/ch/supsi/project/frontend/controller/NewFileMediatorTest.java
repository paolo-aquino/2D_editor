package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.dto.AlertDTO;
import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.model.*;
import ch.supsi.project.frontend.view.AlertView;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

public class NewFileMediatorTest {

    @Test
    public void constructor0() {
        NewFileMediator mediator = new NewFileMediator(null);
        Assertions.assertNotNull(mediator);
        Assertions.assertNull(mediator.handler);
    }

    @Test
    public void constructor1() {
        ImageEditor mockHandler = Mockito.mock(ImageEditor.class);

        NewFileMediator mediator = new NewFileMediator(mockHandler);
        Assertions.assertNotNull(mediator);
        Assertions.assertEquals(mockHandler, mediator.handler);
    }

    @Test
    public void create0() {
        InstantiationException exception = Assertions.assertThrows(InstantiationException.class, () -> {
            NewFileMediator.create(null);
        });

        Assertions.assertEquals("controller handler cannot be null!", exception.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        ImageEditor mockHandler = Mockito.mock(ImageEditor.class);

        NewFileMediator mediator = NewFileMediator.create(mockHandler);
        Assertions.assertNotNull(mediator);
        Assertions.assertEquals(mockHandler, mediator.handler);
    }

    @Test
    public void newPage_withConfirmation() {
        ImageEditor mockHandler = Mockito.mock(ImageEditor.class);
        Image mockImage = Mockito.mock(Image.class);
        Pipeline mockPipeline = Mockito.mock(Pipeline.class);
        Log mockLog = Mockito.mock(Log.class);
        DispatcherComponent mockDispatcher = Mockito.mock(DispatcherComponent.class);
        LocalizationController mockLocalizationController = Mockito.mock(LocalizationController.class);

        Mockito.when(mockHandler.isInProgress()).thenReturn(true);
        Mockito.when(mockLocalizationController.localize("ui.alert.newfile.title")).thenReturn("New Page");
        Mockito.when(mockLocalizationController.localize("ui.alert.newfile.header")).thenReturn("Are you sure you want to open a new file?");
        Mockito.when(mockLocalizationController.localize("ui.alert.newfile.content")).thenReturn("All unsaved progress will be lost.");

        NewFileMediator mediator = new NewFileMediator(mockHandler);
        mediator.localizationController = mockLocalizationController;

        try (MockedStatic<AlertView> alertViewMockedStatic = Mockito.mockStatic(AlertView.class)) {
            alertViewMockedStatic.when(() -> AlertView.show(Mockito.any())).thenReturn(true);

            mediator.newPage(mockImage, mockPipeline, mockLog, mockDispatcher);

            alertViewMockedStatic.verify(() -> AlertView.show(Mockito.any(AlertDTO.class)), Mockito.times(1));
            Mockito.verify(mockImage).resetImage();
            Mockito.verify(mockPipeline).clear();
            Mockito.verify(mockLog).resetLog();
            Mockito.verify(mockHandler).setInProgress(false);
            Mockito.verify(mockDispatcher).setDisable(ProcessState.NOT_STARTED);
        }
    }

    @Test
    public void newPage_withoutConfirmation() {
        ImageEditor mockHandler = Mockito.mock(ImageEditor.class);
        Image mockImage = Mockito.mock(Image.class);
        Pipeline mockPipeline = Mockito.mock(Pipeline.class);
        Log mockLog = Mockito.mock(Log.class);
        DispatcherComponent mockDispatcher = Mockito.mock(DispatcherComponent.class);
        LocalizationController mockLocalizationController = Mockito.mock(LocalizationController.class);

        Mockito.when(mockHandler.isInProgress()).thenReturn(true);
        Mockito.when(mockLocalizationController.localize("ui.alert.newfile.title")).thenReturn("New Page");
        Mockito.when(mockLocalizationController.localize("ui.alert.newfile.header")).thenReturn("Are you sure you want to open a new file?");
        Mockito.when(mockLocalizationController.localize("ui.alert.newfile.content")).thenReturn("All unsaved progress will be lost.");

        NewFileMediator mediator = new NewFileMediator(mockHandler);
        mediator.localizationController = mockLocalizationController;

        try (MockedStatic<AlertView> alertViewMockedStatic = Mockito.mockStatic(AlertView.class)) {
            alertViewMockedStatic.when(() -> AlertView.show(Mockito.any())).thenReturn(false);

            mediator.newPage(mockImage, mockPipeline, mockLog, mockDispatcher);

            alertViewMockedStatic.verify(() -> AlertView.show(Mockito.any(AlertDTO.class)), Mockito.times(1));
            Mockito.verify(mockImage, Mockito.never()).resetImage();
            Mockito.verify(mockPipeline, Mockito.never()).clear();
            Mockito.verify(mockLog, Mockito.never()).resetLog();
            Mockito.verify(mockHandler, Mockito.never()).setInProgress(Mockito.anyBoolean());
            Mockito.verify(mockDispatcher, Mockito.never()).setDisable(Mockito.any());
        }
    }

    @Test
    public void newPage_whenNotInProgress() {
        ImageEditor mockHandler = Mockito.mock(ImageEditor.class);
        Image mockImage = Mockito.mock(Image.class);
        Pipeline mockPipeline = Mockito.mock(Pipeline.class);
        Log mockLog = Mockito.mock(Log.class);
        DispatcherComponent mockDispatcher = Mockito.mock(DispatcherComponent.class);

        Mockito.when(mockHandler.isInProgress()).thenReturn(false);

        NewFileMediator mediator = new NewFileMediator(mockHandler);

        mediator.newPage(mockImage, mockPipeline, mockLog, mockDispatcher);

        Mockito.verify(mockImage).resetImage();
        Mockito.verify(mockPipeline).clear();
        Mockito.verify(mockLog).resetLog();
        Mockito.verify(mockHandler).setInProgress(false);
        Mockito.verify(mockDispatcher).setDisable(ProcessState.NOT_STARTED);
    }
}