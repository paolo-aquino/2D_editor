package ch.supsi.project.frontend.controller;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.frontend.dto.AlertDTO;
import ch.supsi.project.frontend.model.Image;
import ch.supsi.project.frontend.model.ImageEditorHandler;
import ch.supsi.project.frontend.model.UserPreferences;
import ch.supsi.project.frontend.view.AlertView;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class SaveAsFileMediatorTest {

    private ImageEditorHandler mockHandler;
    private Image mockImage;
    private Stage mockParentStage;

    @BeforeEach
    public void setUp() {
        mockHandler = mock(ImageEditorHandler.class);
        mockImage = mock(Image.class);
        mockParentStage = mock(Stage.class);
    }

    @Test
    public void constructorWithNullHandler() {
        SaveAsFileMediator mediator = new SaveAsFileMediator(null);
        assertNotNull(mediator);
        assertNull(mediator.handler);
    }

    @Test
    public void constructorWithValidHandler() {
        SaveAsFileMediator mediator = new SaveAsFileMediator(mockHandler);
        assertNotNull(mediator);
        assertEquals(mockHandler, mediator.handler);
    }

    @Test
    public void factoryMethodWithNullHandler() {
        InstantiationException exception = assertThrows(
                InstantiationException.class,
                () -> SaveAsFileMediator.create(null)
        );
        assertEquals("controller handler cannot be null!", exception.getMessage());
    }

    @Test
    public void factoryMethodWithValidHandler() throws InstantiationException {
        SaveAsFileMediator mediator = SaveAsFileMediator.create(mockHandler);
        assertNotNull(mediator);
        assertEquals(mockHandler, mediator.handler);
    }

    @Test
    public void saveFileAs_withValidFile() throws IOException {
        SaveAsFileMediator mediator = new SaveAsFileMediator(mockHandler);
        mediator.parentStage = mockParentStage;

        File mockFile = mock(File.class);
        Path mockPath = mock(Path.class);

        ImageFile mockImageFile = mock(ImageFile.class);

        when(mockFile.toPath()).thenReturn(mockPath);
        when(mockHandler.getSupportedExtensions()).thenReturn(List.of(".png", ".jpg"));
        when(mockImage.getImage()).thenReturn(mockImageFile);

        try (
                MockedStatic<UserPreferences> userPreferencesMockedStatic = Mockito.mockStatic(UserPreferences.class);
                MockedConstruction<FileChooser> mockedFileChooser = Mockito.mockConstruction(FileChooser.class,
                        (mock, context) -> {
                            ObservableList<FileChooser.ExtensionFilter> mockFilters = FXCollections.observableArrayList();
                            when(mock.getExtensionFilters()).thenReturn(mockFilters);

                            when(mock.showSaveDialog(mockParentStage)).thenReturn(mockFile);
                        })
        ) {
            UserPreferences mockUserPreferences = mock(UserPreferences.class);
            userPreferencesMockedStatic.when(UserPreferences::getInstance).thenReturn(mockUserPreferences);
            when(mockUserPreferences.getUserDefaultDirectoryPath()).thenReturn(mockPath);

            mediator.saveFileAs(mockImage);

            verify(mockHandler).saveImageAs(eq(mockImageFile), eq(mockPath));
        }
    }


    @Test
    public void saveFileAs_withIOException() throws IOException {
        SaveAsFileMediator mediator = new SaveAsFileMediator(mockHandler);
        mediator.parentStage = mockParentStage;

        File mockFile = mock(File.class);
        Path mockPath = mock(Path.class);
        ImageFile mockImageFile = mock(ImageFile.class);

        LocalizationController mockLocalizationController = mock(LocalizationController.class);
        mediator.localizationController = mockLocalizationController;

        when(mockLocalizationController.localize("ui.alert.errorsave.title")).thenReturn("Error Title");
        when(mockLocalizationController.localize("ui.alert.errorsave.header")).thenReturn("Error Header");
        when(mockLocalizationController.localize(anyString())).thenReturn("Localized Message");

        when(mockFile.toPath()).thenReturn(mockPath);
        when(mockHandler.getSupportedExtensions()).thenReturn(List.of(".png", ".jpg"));
        when(mockImage.getImage()).thenReturn(mockImageFile);

        doThrow(new IOException("Save failed")).when(mockHandler).saveImageAs(eq(mockImageFile), eq(mockPath));

        try (
                MockedStatic<UserPreferences> userPreferencesMockedStatic = Mockito.mockStatic(UserPreferences.class);
                MockedConstruction<FileChooser> mockedFileChooser = Mockito.mockConstruction(FileChooser.class,
                        (fileChooser, context) -> {
                            ObservableList<FileChooser.ExtensionFilter> filters = FXCollections.observableArrayList();
                            when(fileChooser.getExtensionFilters()).thenReturn(filters);
                            when(fileChooser.showSaveDialog(mockParentStage)).thenReturn(mockFile);
                        }
                );
                MockedStatic<AlertView> alertViewMockedStatic = Mockito.mockStatic(AlertView.class)
        ) {
            UserPreferences mockUserPreferences = mock(UserPreferences.class);
            userPreferencesMockedStatic.when(UserPreferences::getInstance).thenReturn(mockUserPreferences);
            when(mockUserPreferences.getUserDefaultDirectoryPath()).thenReturn(mockPath);

            alertViewMockedStatic.when(() -> AlertView.show(any(AlertDTO.class))).thenReturn(true);

            mediator.saveFileAs(mockImage);

            alertViewMockedStatic.verify(() -> AlertView.show(any(AlertDTO.class)), times(1));
            verify(mockHandler).saveImageAs(mockImageFile, mockPath);
        }
    }

    @Test
    public void saveFileAs_withNullFile() throws IOException {
        SaveAsFileMediator mediator = new SaveAsFileMediator(mockHandler);
        mediator.parentStage = mockParentStage;

        try (
                MockedStatic<UserPreferences> userPreferencesMockedStatic = Mockito.mockStatic(UserPreferences.class);
                MockedConstruction<FileChooser> mockedFileChooser = Mockito.mockConstruction(FileChooser.class,
                        (fileChooser, context) -> {
                            ObservableList<FileChooser.ExtensionFilter> filters = FXCollections.observableArrayList();
                            when(fileChooser.getExtensionFilters()).thenReturn(filters);

                            when(fileChooser.showSaveDialog(mockParentStage)).thenReturn(null);
                        }
                )
        ) {
            UserPreferences mockUserPreferences = mock(UserPreferences.class);
            userPreferencesMockedStatic.when(UserPreferences::getInstance).thenReturn(mockUserPreferences);
            when(mockUserPreferences.getUserDefaultDirectoryPath()).thenReturn(mock(Path.class));

            mediator.saveFileAs(mockImage);

            verify(mockHandler, never()).saveImageAs(any(), any());
        }
    }
}