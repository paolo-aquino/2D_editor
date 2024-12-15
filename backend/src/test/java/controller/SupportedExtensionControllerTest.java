package controller;

import ch.supsi.project.backend.images.type.FileType;
import ch.supsi.project.backend.Controller.SupportedExtensionController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mockStatic;

public class SupportedExtensionControllerTest {

    private SupportedExtensionController supportedExtensionController;

    @BeforeEach
    void setUp() {
        supportedExtensionController = SupportedExtensionController.getInstance();
    }

    @Test
    void testGetSupportedExtensions() {
        List<String> mockExtensions = Arrays.asList(".pbm", ".ppm", ".pgm");

        try (MockedStatic<FileType> fileTypeMockedStatic = mockStatic(FileType.class)) {
            fileTypeMockedStatic.when(FileType::getSupportedExtensions).thenReturn(mockExtensions);

            List<String> result = supportedExtensionController.getSupportedExtensions();

            assertEquals(mockExtensions, result);
            fileTypeMockedStatic.verify(FileType::getSupportedExtensions, Mockito.times(1));
        }
    }
}
