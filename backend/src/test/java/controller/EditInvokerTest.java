package controller;

import ch.supsi.project.backend.Controller.EditInvoker;
import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.backend.images.edit.Visitor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

public class EditInvokerTest {

    private EditInvoker editInvoker;
    private Visitor flipHorizontal;
    private Visitor flipVertical;
    private Visitor negative;
    private Visitor rotateRight;
    private Visitor rotateLeft;

    @BeforeEach
    void setUp() {
        flipHorizontal = Mockito.mock(Visitor.class);
        flipVertical = Mockito.mock(Visitor.class);
        negative = Mockito.mock(Visitor.class);
        rotateRight = Mockito.mock(Visitor.class);
        rotateLeft = Mockito.mock(Visitor.class);

        editInvoker = EditInvoker.getInstance();

        try {
            var flipHorizontalField = EditInvoker.class.getDeclaredField("flipHorizontal");
            flipHorizontalField.setAccessible(true);
            flipHorizontalField.set(editInvoker, flipHorizontal);

            var flipVerticalField = EditInvoker.class.getDeclaredField("flipVertical");
            flipVerticalField.setAccessible(true);
            flipVerticalField.set(editInvoker, flipVertical);

            var negativeField = EditInvoker.class.getDeclaredField("negative");
            negativeField.setAccessible(true);
            negativeField.set(editInvoker, negative);

            var rotateRightField = EditInvoker.class.getDeclaredField("rotateRight");
            rotateRightField.setAccessible(true);
            rotateRightField.set(editInvoker, rotateRight);

            var rotateLeftField = EditInvoker.class.getDeclaredField("rotateLeft");
            rotateLeftField.setAccessible(true);
            rotateLeftField.set(editInvoker, rotateLeft);
        } catch (Exception e) {
            throw new RuntimeException("Error in test configuration: " + e.getMessage());
        }
    }

    @Test
    void testFlipVertical() {
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        editInvoker.flipVerticaly(imageFile);

        verify(imageFile).accept(flipVertical);
    }

    @Test
    void testFlipHorizontal() {
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        editInvoker.flipHorizontaly(imageFile);

        verify(imageFile).accept(flipHorizontal);
    }

    @Test
    void testRotateRight() {
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        editInvoker.rotateRight(imageFile);

        verify(imageFile).accept(rotateRight);
    }

    @Test
    void testRotateLeft() {
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        editInvoker.rotateLeft(imageFile);

        verify(imageFile).accept(rotateLeft);
    }

    @Test
    void testNegative() {
        ImageFile imageFile = Mockito.mock(ImageFile.class);

        editInvoker.negative(imageFile);

        verify(imageFile).accept(negative);
    }
}
