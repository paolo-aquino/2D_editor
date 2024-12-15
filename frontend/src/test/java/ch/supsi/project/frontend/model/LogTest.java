package ch.supsi.project.frontend.model;

import ch.supsi.project.frontend.dto.LogDTO;
import ch.supsi.project.frontend.observer.LogObserver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LogTest {

    private Log log;
    private LogObserver mockObserver;

    @BeforeEach
    public void setUp() {
        log = new Log();
        mockObserver = mock(LogObserver.class);
        log.registerObserver(mockObserver);
    }

    @Test
    public void initialState_noObservers_noLog() {
        assertTrue(log.getObservers().contains(mockObserver), "Observer should be registered");
        assertNull(log.getObject(), "Initial log should be null");
    }

    @Test
    public void addOperations_withNullOperations_setsNullLogDTO() {
        log.addOperations(null);

        LogDTO result = log.getObject();
        assertNotNull(result, "LogDTO object should not be null even with null operations");
        assertNull(result.operations(), "Operations in LogDTO should be null");
        assertFalse(result.undo(), "isOperationRemoved should be false");

        verify(mockObserver, times(1)).update(result);
    }

    @Test
    public void addOperations_withValidOperations_setsLogDTO() {
        List<String> operations = List.of("Operation1", "Operation2");
        log.addOperations(operations);

        LogDTO result = log.getObject();
        assertNotNull(result, "LogDTO should not be null");
        assertEquals(operations, result.operations(), "Operations in LogDTO should match the input list");
        assertFalse(result.undo(), "isOperationRemoved should be false");

        verify(mockObserver, times(1)).update(result);
    }

    @Test
    public void removeLastOperation_withNoOperations_doesNothing() {
        log.addOperations(null);
        log.removeLastOperation();

        LogDTO result = log.getObject();
        assertNotNull(result, "LogDTO should still exist");
        assertNull(result.operations(), "Operations should remain null");

        verify(mockObserver, times(1)).update(result); // No additional notifyObservers call
    }

    @Test
    public void removeLastOperation_removesLastOperationSuccessfully() {
        List<String> operations = List.of("Operation1", "Operation2", "Operation3");
        log.addOperations(operations);

        log.removeLastOperation();

        LogDTO result = log.getObject();
        assertNotNull(result, "LogDTO should not be null");
        assertEquals(List.of("Operation1", "Operation2"), result.operations(), "Last operation should be removed");
        assertTrue(result.undo(), "isOperationRemoved should be true");

        verify(mockObserver, times(1)).update(result); // First for addOperations, second for removeLastOperation
    }

    @Test
    public void resetLog_resetsLogToNull() {
        List<String> operations = List.of("Operation1", "Operation2");
        log.addOperations(operations);

        log.resetLog();

        assertNull(log.getObject(), "LogDTO should be null after reset");
        verify(mockObserver, times(2)).update(any());
    }

    @Test
    public void isListEmpty_whenLogIsNull_returnsTrue() {
        assertTrue(log.isListEmpty(), "Log should be empty when no operations are added");
    }

    @Test
    public void isListEmpty_whenOperationsAreNull_returnsTrue() {
        log.addOperations(null);
        assertTrue(log.isListEmpty(), "Log should be empty when operations are null");
    }

    @Test
    public void isListEmpty_whenOperationsAreEmpty_returnsTrue() {
        log.addOperations(List.of());
        assertTrue(log.isListEmpty(), "Log should be empty when operations list is empty");
    }

    @Test
    public void isListEmpty_whenOperationsExist_returnsFalse() {
        log.addOperations(List.of("Operation1", "Operation2"));
        assertFalse(log.isListEmpty(), "Log should not be empty when operations exist");
    }
}
