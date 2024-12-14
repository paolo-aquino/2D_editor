package controller;

import ch.supsi.project.backend.Controller.EditController;
import ch.supsi.project.backend.Controller.EditInvoker;
import ch.supsi.project.backend.images.memento.CaretakerInterface;
import ch.supsi.project.backend.images.type.ImageFile;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

public class EditControllerTest {

    private EditController editController;
    private EditInvoker editInvoker;
    private CaretakerInterface caretakerInterface;

    @BeforeEach
    void setUp() {
        editInvoker = Mockito.mock(EditInvoker.class);
        caretakerInterface = Mockito.mock(CaretakerInterface.class);

        editController = EditController.getInstance();

        try {
            var editInvokerField = EditController.class.getDeclaredField("editInvoker");
            editInvokerField.setAccessible(true);
            editInvokerField.set(editController, editInvoker);

            var caretakerField = EditController.class.getDeclaredField("caretakerInterface");
            caretakerField.setAccessible(true);
            caretakerField.set(editController, caretakerInterface);
        } catch (Exception e) {
            throw new RuntimeException("Error in text configuration: " + e.getMessage());
        }
    }

    @Test
    void testFlipVertical() {
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        editController.flipVertical(imageFile);

        verify(caretakerInterface).saveState(imageFile);
        verify(editInvoker).flipVerticaly(imageFile);
    }

    @Test
    void testFlipHorizontal() {
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        editController.flipHorizontal(imageFile);

        verify(caretakerInterface).saveState(imageFile);
        verify(editInvoker).flipHorizontaly(imageFile);
    }

    @Test
    void testRotateRight() {
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        editController.rotateRight(imageFile);

        verify(caretakerInterface).saveState(imageFile);
        verify(editInvoker).rotateRight(imageFile);
    }

    @Test
    void testRotateLeft() {
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        editController.rotateLeft(imageFile);

        verify(caretakerInterface).saveState(imageFile);
        verify(editInvoker).rotateLeft(imageFile);
    }

    @Test
    void testNegative() {
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        editController.negative(imageFile);

        verify(caretakerInterface).saveState(imageFile);
        verify(editInvoker).negative(imageFile);
    }
}
