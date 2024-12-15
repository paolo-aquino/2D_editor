package ch.supsi.project.frontend.model;

import ch.supsi.project.backend.images.type.ImageFile;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ImageOperationTest {

    @Test
    public void constructor_initializesFieldsCorrectly() {
        String expectedDescription = "Rotates the image to the left.";
        String expectedLogName = "ROTATE_LEFT";

        ImageOperation imageOperation = new ImageOperation("",expectedDescription, expectedLogName) {
            @Override
            public void execute(ImageFile imageFile) {

            }
        };

        assertEquals(expectedDescription, imageOperation.getOperationDescription(), "The operationDescription should match the given value.");
        assertEquals(expectedLogName, imageOperation.getLogName(), "The logName should match the given value.");
    }

    @Test
    public void getOperationDescription_returnsCorrectDescription() {
        String expectedDescription = "Applies a negative filter.";

        ImageOperation imageOperation = new ImageOperation("",expectedDescription, "NEGATIVE") {
            @Override
            public void execute(ImageFile imageFile) {

            }
        };

        String result = imageOperation.getOperationDescription();

        assertEquals(expectedDescription, result, "getOperationDescription() should return the operationDescription.");
    }

    @Test
    public void getLogName_returnsCorrectLogName() {
        String expectedLogName = "FLIP_HORIZONTAL";

        ImageOperation imageOperation = new ImageOperation("","Flips the image horizontally.", expectedLogName) {
            @Override
            public void execute(ImageFile imageFile) {

            }
        };

        String result = imageOperation.getLogName();

        assertEquals(expectedLogName, result, "getLogName() should return the logName.");
    }
}
