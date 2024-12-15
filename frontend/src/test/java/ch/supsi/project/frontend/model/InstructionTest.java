package ch.supsi.project.frontend.model;

import ch.supsi.project.frontend.dto.InstructionDTO;
import ch.supsi.project.frontend.observer.InstructionObserver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class InstructionTest {

    private Instruction instruction;
    private InstructionObserver mockObserver;

    @BeforeEach
    public void setUp() {
        instruction = new Instruction();
        mockObserver = mock(InstructionObserver.class);
    }

    @Test
    public void initialState_noObservers_noInstruction() {
        assertTrue(instruction.getObservers().isEmpty(), "Observers list should initially be empty");
        assertNull(instruction.getObject(), "Initial instruction should be null");
    }

    @Test
    public void setInstruction_updatesInstructionAndNotifiesObservers() {
        String imagePath = "path/to/image.ppm";
        ImageOperation mockImageOperation = mock(ImageOperation.class);

        when(mockImageOperation.getOperationDescription()).thenReturn("Flip the image horizontally");

        instruction.registerObserver(mockObserver);

        instruction.setInstruction(imagePath, mockImageOperation);

        InstructionDTO result = instruction.getObject();

        assertNotNull(result, "The instruction should not be null after being set");
        assertEquals(imagePath, result.imagePath(), "The imagePath should match the set value");
        assertEquals(mockImageOperation, result.operation(), "The image operation should match the set value");
        assertEquals("Flip the image horizontally", result.operation().getOperationDescription(),
                "Operation description should match the stubbed value");

        verify(mockObserver, times(1)).update(result);
    }

    @Test
    public void registerObserver_addsObserverSuccessfully() {
        instruction.registerObserver(mockObserver);

        assertTrue(instruction.getObservers().contains(mockObserver), "The observer should be added to the list");
    }

    @Test
    public void removeObserver_removesObserverSuccessfully() {
        instruction.registerObserver(mockObserver);
        assertTrue(instruction.getObservers().contains(mockObserver), "Observer should be initially present");

        instruction.removeObserver(mockObserver);

        assertFalse(instruction.getObservers().contains(mockObserver), "Observer should be removed from the list");
    }

    @Test
    public void notifyObservers_notifiesAllRegisteredObservers() {
        instruction.registerObserver(mockObserver);

        String imagePath = "path/to/image.ppm";
        ImageOperation mockImageOperation = mock(ImageOperation.class);
        InstructionDTO expectedDTO = new InstructionDTO(imagePath, mockImageOperation);

        instruction.setInstruction(imagePath, mockImageOperation);

        InstructionDTO result = instruction.getObject();
        assertEquals(expectedDTO.imagePath(), result.imagePath(), "The imagePath should match the expected value");
        assertEquals(expectedDTO.operation(), result.operation(), "The operation should match the expected value");

        verify(mockObserver, times(1)).update(result);
    }
}
