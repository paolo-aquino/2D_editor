package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.dto.InstructionDTO;
import ch.supsi.project.frontend.model.ImageOperation;
import ch.supsi.project.frontend.model.InstructionHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

public class ButtonOperationControllerTest {

    @Test
    public void constructor0() {
        ButtonOperationController controller = new ButtonOperationController(null);
        Assertions.assertNotNull(controller);
        Assertions.assertNull(controller.handler);
    }

    @Test
    public void constructor1() {
        InstructionHandler mockHandler = Mockito.mock(InstructionHandler.class);

        ButtonOperationController controller = new ButtonOperationController(mockHandler);
        Assertions.assertNotNull(controller);
        Assertions.assertEquals(mockHandler, controller.handler);
    }

    @Test
    public void create0() {
        InstantiationException exception = Assertions.assertThrows(InstantiationException.class, () -> {
            ButtonOperationController.create(null);
        });

        Assertions.assertEquals("controller handler cannot be null!", exception.getMessage());
    }

    @Test
    public void create1() throws InstantiationException {
        InstructionHandler mockHandler = Mockito.mock(InstructionHandler.class);

        ButtonOperationController controller = ButtonOperationController.create(mockHandler);
        Assertions.assertNotNull(controller);
        Assertions.assertEquals(mockHandler, controller.handler);
    }

    @Test
    public void addInstruction() {
        InstructionHandler mockHandler = Mockito.mock(InstructionHandler.class);
        ButtonOperationController controller = new ButtonOperationController(mockHandler);

        String mockImagePath = "test/image/path";
        ImageOperation mockOperation = Mockito.mock(ImageOperation.class);
        InstructionDTO mockInstruction = new InstructionDTO(mockImagePath, mockOperation);

        controller.addInstruction(mockInstruction);

        ArgumentCaptor<String> imagePathCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<ImageOperation> operationCaptor = ArgumentCaptor.forClass(ImageOperation.class);
        Mockito.verify(mockHandler).setInstruction(imagePathCaptor.capture(), operationCaptor.capture());

        Assertions.assertEquals(mockImagePath, imagePathCaptor.getValue());
        Assertions.assertEquals(mockOperation, operationCaptor.getValue());
    }
}