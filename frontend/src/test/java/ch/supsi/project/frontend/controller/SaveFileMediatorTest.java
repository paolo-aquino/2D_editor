package ch.supsi.project.frontend.controller;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.frontend.composite.DispatcherComponent;
import ch.supsi.project.frontend.model.Image;
import ch.supsi.project.frontend.model.ImageEditorHandler;
import ch.supsi.project.frontend.model.ProcessState;
import ch.supsi.project.frontend.view.AlertView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class SaveFileMediatorTest {

    private ImageEditorHandler mockHandler;
    private Image mockImage;
    private DispatcherComponent mockComponent;

    @BeforeEach
    public void setUp() {
        mockHandler = mock(ImageEditorHandler.class);
        mockImage = mock(Image.class);
        mockComponent = mock(DispatcherComponent.class);
    }

    @Test
    public void constructor_withNullHandler() {
        SaveFileMediator mediator = new SaveFileMediator(null);
        assertNotNull(mediator);
        assertNull(mediator.handler);
    }

    @Test
    public void constructor_withValidHandler() {
        SaveFileMediator mediator = new SaveFileMediator(mockHandler);
        assertNotNull(mediator);
        assertEquals(mockHandler, mediator.handler);
    }

    @Test
    public void create_withNullHandler_throwsException() {
        InstantiationException exception = assertThrows(
                InstantiationException.class,
                () -> SaveFileMediator.create(null)
        );
        assertEquals("controller handler cannot be null!", exception.getMessage());
    }

    @Test
    public void create_withValidHandler() throws InstantiationException {
        SaveFileMediator mediator = SaveFileMediator.create(mockHandler);
        assertNotNull(mediator);
        assertEquals(mockHandler, mediator.handler);
    }

    @Test
    public void saveFilePath() throws IOException {
        SaveFileMediator mediator = new SaveFileMediator(mockHandler);
        mediator.localizationController = mock(LocalizationController.class);

        ImageFile mockImageFile = mock(ImageFile.class);

        when(mockImage.getImage()).thenReturn(mockImageFile);

        mediator.saveFile(mockImage, mockComponent);

        verify(mockHandler).saveImage(mockImageFile);
        verify(mockComponent).setDisable(ProcessState.MODIFIED);
    }


    @Test
    public void saveFilewithIOException() throws IOException {
        SaveFileMediator mediator = new SaveFileMediator(mockHandler);
        mediator.localizationController = mock(LocalizationController.class);

        ImageFile mockImageFile = mock(ImageFile.class);

        when(mockImage.getImage()).thenReturn(mockImageFile);

        doThrow(new IOException("Save failed")).when(mockHandler).saveImage(mockImageFile);

        when(mediator.localizationController.localize("ui.alert.errorsave.title")).thenReturn("Error Title");
        when(mediator.localizationController.localize("ui.alert.errorsave.header")).thenReturn("Error Header");

        try (MockedStatic<AlertView> alertViewMockedStatic = Mockito.mockStatic(AlertView.class)) {
            mediator.saveFile(mockImage, mockComponent);

            alertViewMockedStatic.verify(() -> AlertView.show(
                    argThat(alert ->
                            alert.title().equals("Error Title") &&
                                    alert.header().equals("Error Header") &&
                                    alert.content().equals("Save failed")
                    )
            ), times(1));
            verify(mockComponent).setDisable(ProcessState.MODIFIED); // State update still happens
        }
    }
}