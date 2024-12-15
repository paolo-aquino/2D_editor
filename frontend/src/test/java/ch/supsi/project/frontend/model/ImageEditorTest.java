package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.Controller.*;
import ch.supsi.project.backend.images.type.ImageFile;
import org.junit.jupiter.api.*;
import org.mockito.MockedStatic;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ImageEditorTest {

    private ImageEditor imageEditor;

    private LoadSaveController mockLoadSaveController;
    private EditController mockEditController;
    private UndoController mockUndoController;
    private SupportedExtensionController mockSupportedExtensionController;

    private MockedStatic<LoadSaveController> loadSaveControllerStatic;
    private MockedStatic<EditController> editControllerStatic;
    private MockedStatic<UndoController> undoControllerStatic;
    private MockedStatic<SupportedExtensionController> supportedExtensionControllerStatic;

    @BeforeEach
    public void setUp() throws ReflectiveOperationException {
        loadSaveControllerStatic = mockStatic(LoadSaveController.class);
        editControllerStatic = mockStatic(EditController.class);
        undoControllerStatic = mockStatic(UndoController.class);
        supportedExtensionControllerStatic = mockStatic(SupportedExtensionController.class);

        mockLoadSaveController = mock(LoadSaveController.class);
        mockEditController = mock(EditController.class);
        mockUndoController = mock(UndoController.class);
        mockSupportedExtensionController = mock(SupportedExtensionController.class);

        loadSaveControllerStatic.when(LoadSaveController::getInstance).thenReturn(mockLoadSaveController);
        editControllerStatic.when(EditController::getInstance).thenReturn(mockEditController);
        undoControllerStatic.when(UndoController::getInstance).thenReturn(mockUndoController);
        supportedExtensionControllerStatic.when(SupportedExtensionController::getInstance).thenReturn(mockSupportedExtensionController);

        resetSingleton();

        imageEditor = ImageEditor.getInstance();
    }

    private void resetSingleton() throws ReflectiveOperationException {
        var instanceField = ImageEditor.class.getDeclaredField("instance");
        instanceField.setAccessible(true);
        instanceField.set(null, null);
    }

    @AfterEach
    public void tearDown() {
        loadSaveControllerStatic.close();
        editControllerStatic.close();
        undoControllerStatic.close();
        supportedExtensionControllerStatic.close();
    }

    @Test
    public void isInProgress_and_setInProgress_behaveCorrectly() {
        assertFalse(imageEditor.isInProgress());

        imageEditor.setInProgress(true);
        assertTrue(imageEditor.isInProgress());

        imageEditor.setInProgress(false);
        assertFalse(imageEditor.isInProgress());
    }

    @Test
    public void getCurrentImagePath_and_setCurrentImagePath_workCorrectly() {
        Path mockPath = mock(Path.class);

        imageEditor.setCurrentImagePath(mockPath);
        assertEquals(mockPath, imageEditor.getCurrentImagePath());
    }

    @Test
    public void loadImage_callsLoadSaveController() throws IOException {
        Path mockPath = mock(Path.class);
        ImageFile mockImageFile = mock(ImageFile.class);

        when(mockLoadSaveController.loadImage(mockPath)).thenReturn(mockImageFile);

        ImageFile result = imageEditor.loadImage(mockPath);

        assertEquals(mockImageFile, result);
        verify(mockLoadSaveController, times(1)).loadImage(mockPath);
    }

    @Test
    public void saveImage_callsLoadSaveController() throws IOException {
        ImageFile mockImageFile = mock(ImageFile.class);
        Path mockPath = mock(Path.class);

        imageEditor.setCurrentImagePath(mockPath);
        imageEditor.saveImage(mockImageFile);

        verify(mockLoadSaveController, times(1)).saveImage(mockImageFile, mockPath);
    }

    @Test
    public void saveImageAs_callsLoadSaveController() throws IOException {
        ImageFile mockImageFile = mock(ImageFile.class);
        Path mockPath = mock(Path.class);

        imageEditor.saveImageAs(mockImageFile, mockPath);

        verify(mockLoadSaveController, times(1)).saveImageAs(mockImageFile, mockPath);
    }

    @Test
    public void flipVertical_callsEditController() {
        ImageFile mockImageFile = mock(ImageFile.class);

        imageEditor.flipVertical(mockImageFile);

        verify(mockEditController, times(1)).flipVertical(mockImageFile);
    }

    @Test
    public void flipHorizontal_callsEditController() {
        ImageFile mockImageFile = mock(ImageFile.class);

        imageEditor.flipHorizontal(mockImageFile);

        verify(mockEditController, times(1)).flipHorizontal(mockImageFile);
    }

    @Test
    public void rotateRight_callsEditController() {
        ImageFile mockImageFile = mock(ImageFile.class);

        imageEditor.rotateRight(mockImageFile);

        verify(mockEditController, times(1)).rotateRight(mockImageFile);
    }

    @Test
    public void rotateLeft_callsEditController() {
        ImageFile mockImageFile = mock(ImageFile.class);

        imageEditor.rotateLeft(mockImageFile);

        verify(mockEditController, times(1)).rotateLeft(mockImageFile);
    }

    @Test
    public void negative_callsEditController() {
        ImageFile mockImageFile = mock(ImageFile.class);

        imageEditor.negative(mockImageFile);

        verify(mockEditController, times(1)).negative(mockImageFile);
    }

    @Test
    public void undo_callsUndoController() {
        ImageFile mockImageFile = mock(ImageFile.class);

        imageEditor.undo(mockImageFile);

        verify(mockUndoController, times(1)).undo(mockImageFile);
    }

    @Test
    public void getSupportedExtensions_callsSupportedExtensionController() {
        List<String> mockExtensions = List.of(".png", ".jpg");
        when(mockSupportedExtensionController.getSupportedExtensions()).thenReturn(mockExtensions);

        List<String> result = imageEditor.getSupportedExtensions();

        assertEquals(mockExtensions, result);
        verify(mockSupportedExtensionController, times(1)).getSupportedExtensions();
    }
}