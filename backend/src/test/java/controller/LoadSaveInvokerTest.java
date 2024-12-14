package controller;

import ch.supsi.project.backend.images.persistance.PersistanceManagerInterface;
import ch.supsi.project.backend.Controller.LoadSaveInvoker;
import ch.supsi.project.backend.images.type.ImageFile;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

public class LoadSaveInvokerTest {

    private LoadSaveInvoker loadSaveInvoker;
    private PersistanceManagerInterface persistanceManagerInterface;

    @BeforeEach
    void setUp() {
        persistanceManagerInterface = Mockito.mock(PersistanceManagerInterface.class);

        loadSaveInvoker = LoadSaveInvoker.getInstance();

        try {
            var persistanceManagerField = LoadSaveInvoker.class.getDeclaredField("persistanceManagerInterface");
            persistanceManagerField.setAccessible(true);
            persistanceManagerField.set(loadSaveInvoker, persistanceManagerInterface);
        } catch (Exception e) {
            throw new RuntimeException("Error in test configuration: " + e.getMessage());
        }
    }

    @Test
    void testLoadImage() throws IOException {
        Path filePath = Path.of("/mock/path/to/image");
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        when(persistanceManagerInterface.loadImage(filePath.toAbsolutePath().toString())).thenReturn(imageFile);

        ImageFile result = loadSaveInvoker.loadImage(filePath);

        verify(persistanceManagerInterface).loadImage(filePath.toAbsolutePath().toString());
        assertSame(imageFile, result);
    }

    @Test
    void testSaveImage() throws IOException {
        Path filePath = Path.of("/mock/path/to/image");
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        loadSaveInvoker.saveImage(imageFile, filePath);

        verify(persistanceManagerInterface).saveImage(imageFile, filePath.toAbsolutePath().toString());
    }

    @Test
    void testSaveImageAs() throws IOException {
        Path filePath = Path.of("/mock/path/to/image");
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        loadSaveInvoker.saveImageAs(imageFile, filePath);

        verify(persistanceManagerInterface).saveImageAs(imageFile, filePath.toAbsolutePath().toString());
    }
}