package controller;

import ch.supsi.project.backend.images.memento.CaretakerInterface;
import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.backend.Controller.UndoController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

public class UndoControllerTest {

    private UndoController undoController;
    private CaretakerInterface caretakerInterface;

    @BeforeEach
    void setUp() {
        caretakerInterface = Mockito.mock(CaretakerInterface.class);

        undoController = UndoController.getInstance();

        try {
            var caretakerField = UndoController.class.getDeclaredField("caretakerInterface");
            caretakerField.setAccessible(true);
            caretakerField.set(undoController, caretakerInterface);
        } catch (Exception e) {
            throw new RuntimeException("Error in test configuration: " + e.getMessage());
        }
    }

    @Test
    void testUndo() {
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        undoController.undo(imageFile);

        verify(caretakerInterface).undo(imageFile);
    }
}
