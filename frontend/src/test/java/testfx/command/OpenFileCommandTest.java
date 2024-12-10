package testfx.command;

import ch.supsi.project.frontend.command.OpenFileCommand;
import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.ImageVisibleController;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.controller.UIElementController;
import ch.supsi.project.frontend.model.ImageEditor;
import javafx.stage.Stage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class OpenFileCommandTest {
    @Test
    public void constructor0(){
        OpenFileCommand openFileMenuCommand = new OpenFileCommand(null, null,  null, null, null, null);
        Assertions.assertNotNull(openFileMenuCommand);
    }

    @Test
    public void constructor1(){
        ImageEditor imageEditor = Mockito.mock(ImageEditor.class);
        ImageController imageController = Mockito.mock(ImageController.class);
        LocalizationController localizationController = Mockito.mock(LocalizationController.class);
        ImageVisibleController imageVisibleController = Mockito.mock(ImageVisibleController.class);
        UIElementController uiElementController = Mockito.mock(UIElementController.class);
        Stage stage = Mockito.mock(Stage.class);
        OpenFileCommand openFileMenuCommand = new OpenFileCommand(imageEditor, imageController, localizationController,imageVisibleController,uiElementController, stage);
        Assertions.assertNull(openFileMenuCommand);
    }



}
