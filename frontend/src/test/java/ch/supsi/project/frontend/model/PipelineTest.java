package ch.supsi.project.frontend.model;

import ch.supsi.project.frontend.dto.PipelineDTO;
import ch.supsi.project.frontend.observer.PipelineObserver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PipelineTest {

    private Pipeline pipeline;
    private PipelineObserver mockObserver;

    @BeforeEach
    void setUp() {
        pipeline = new Pipeline();
        mockObserver = mock(PipelineObserver.class);
        pipeline.registerObserver(mockObserver);
    }

    @Test
    void testInitialState() {
        assertTrue(pipeline.getObservers().contains(mockObserver), "Observer should be registered successfully");
        assertTrue(pipeline.getOperations().isEmpty(), "Operations list should initially be empty");
        assertNull(pipeline.getObject(), "Pipeline object should initially be null");
    }

    @Test
    void testSetPipeline_addsOperationAndNotifiesObservers() {
        ImageOperation mockOperation = mock(ImageOperation.class);
        PipelineDTO pipelineDTO = new PipelineDTO(mockOperation, true);

        pipeline.setPipeline(pipelineDTO);

        assertEquals(1, pipeline.getOperations().size(), "Operations list should contain one operation");
        assertEquals(mockOperation, pipeline.getOperations().get(0), "Operations list should include the correct operation");
        assertEquals(pipelineDTO, pipeline.getObject(), "Pipeline object should match the set PipelineDTO");

        verify(mockObserver, times(1)).update(pipelineDTO);
    }

    @Test
    void testClear_removesAllOperationsAndNotifiesObservers() {
        ImageOperation mockOperation1 = mock(ImageOperation.class);
        ImageOperation mockOperation2 = mock(ImageOperation.class);

        pipeline.setPipeline(new PipelineDTO(mockOperation1, true));
        pipeline.setPipeline(new PipelineDTO(mockOperation2, true));

        assertEquals(2, pipeline.getOperations().size(), "Operations list should have two operations");

        pipeline.clear();

        assertTrue(pipeline.getOperations().isEmpty(), "Operations list should be empty after clear");
        assertNull(pipeline.getObject(), "Pipeline object should be null after clear");

        verify(mockObserver, times(2)).update(any(PipelineDTO.class));
    }

    @Test
    void testToggleVisibility_notifiesObserversWithVisibilityChange() {
        pipeline.toggleVisibility();

        PipelineDTO result = pipeline.getObject();

        assertNotNull(result, "PipelineDTO should not be null after toggleVisibility");
        assertFalse(result.visible(), "Visibility should be toggled to false");

        verify(mockObserver, times(1)).update(result);

        pipeline.toggleVisibility();

        PipelineDTO resultAfterSecondToggle = pipeline.getObject();

        assertTrue(resultAfterSecondToggle.visible(), "Visibility should be toggled back to true");
        verify(mockObserver, times(1)).update(resultAfterSecondToggle);
    }

    @Test
    void testGetOperations_returnsCorrectOperations() {
        ImageOperation mockOperation1 = mock(ImageOperation.class);
        ImageOperation mockOperation2 = mock(ImageOperation.class);

        pipeline.setPipeline(new PipelineDTO(mockOperation1, true));
        pipeline.setPipeline(new PipelineDTO(mockOperation2, true));

        List<ImageOperation> operations = pipeline.getOperations();

        assertEquals(2, operations.size(), "Operations list should have two elements");
        assertEquals(mockOperation1, operations.get(0), "First operation should match mockOperation1");
        assertEquals(mockOperation2, operations.get(1), "Second operation should match mockOperation2");
    }
}