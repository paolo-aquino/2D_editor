package controller;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.backend.Controller.LoadSaveController;
import ch.supsi.project.backend.Controller.LoadSaveInvoker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

public class LoadSaveControllerTest {

    private LoadSaveController loadSaveController;
    private LoadSaveInvoker loadSaveInvoker;

    @BeforeEach
    void setUp() {
        loadSaveInvoker = Mockito.mock(LoadSaveInvoker.class);

        loadSaveController = LoadSaveController.getInstance();

        try {
            var loadSaveInvokerField = LoadSaveController.class.getDeclaredField("loadSaveInvoker");
            loadSaveInvokerField.setAccessible(true);
            loadSaveInvokerField.set(loadSaveController, loadSaveInvoker);
        } catch (Exception e) {
            throw new RuntimeException("Error in test configuration: " + e.getMessage());
        }
    }

    @Test
    void testLoadImage() throws IOException {
        Path filePath = Path.of("/mock/path/to/image");
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        when(loadSaveInvoker.loadImage(filePath)).thenReturn(imageFile);

        ImageFile result = loadSaveController.loadImage(filePath);

        verify(loadSaveInvoker).loadImage(filePath);
        assertSame(imageFile, result);
    }

    @Test
    void testSaveImage() throws IOException {
        Path filePath = Path.of("/mock/path/to/image");
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        loadSaveController.saveImage(imageFile, filePath);

        verify(loadSaveInvoker).saveImage(imageFile, filePath.toAbsolutePath());
    }

    @Test
    void testSaveImageAs() throws IOException {
        Path filePath = Path.of("/mock/path/to/image");
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        loadSaveController.saveImageAs(imageFile, filePath);

        verify(loadSaveInvoker).saveImageAs(imageFile, filePath.toAbsolutePath());
    }
}
