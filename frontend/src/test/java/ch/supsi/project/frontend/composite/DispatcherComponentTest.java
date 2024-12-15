package ch.supsi.project.frontend.composite;

import ch.supsi.project.frontend.model.ProcessState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DispatcherComponentTest {

    private DispatcherComponent dispatcher;
    private MockControlComponent mockComponent1;
    private MockControlComponent mockComponent2;

    @BeforeEach
    void setUp() {
        dispatcher = new DispatcherComponent(ProcessState.NOT_STARTED);
        mockComponent1 = new MockControlComponent();
        mockComponent2 = new MockControlComponent();
    }

    @Test
    void testAddControlComponent() {
        dispatcher.addControlComponent(mockComponent1);
        dispatcher.addControlComponent(mockComponent2);

        List<ControlComponent> components = dispatcher.getComponents();
        assertEquals(2, components.size(), "Dispatcher should contain 2 components after addition.");
        assertTrue(components.contains(mockComponent1), "Dispatcher should contain mockComponent1.");
        assertTrue(components.contains(mockComponent2), "Dispatcher should contain mockComponent2.");
    }

    @Test
    void testRemoveControlComponent() {
        dispatcher.addControlComponent(mockComponent1);
        dispatcher.addControlComponent(mockComponent2);

        dispatcher.removeControlComponent(mockComponent1);
        List<ControlComponent> components = dispatcher.getComponents();

        assertEquals(1, components.size(), "Dispatcher should contain 1 component after removal.");
        assertFalse(components.contains(mockComponent1), "Dispatcher should not contain mockComponent1.");
        assertTrue(components.contains(mockComponent2), "Dispatcher should still contain mockComponent2.");
    }

    @Test
    void testSetLoadedState() {
        dispatcher.addControlComponent(mockComponent1);
        dispatcher.addControlComponent(mockComponent2);

        dispatcher.setEnable(ProcessState.LOADED);

        assertEquals(ProcessState.LOADED, mockComponent1.getState(), "Component 1 state should be LOADED.");
        assertEquals(ProcessState.LOADED, mockComponent2.getState(), "Component 2 state should be LOADED.");
    }

    @Test
    void testSetInProgressState() {
        dispatcher.addControlComponent(mockComponent1);
        dispatcher.addControlComponent(mockComponent2);

        dispatcher.setEnable(ProcessState.IN_PROGRESS);

        assertEquals(ProcessState.IN_PROGRESS, mockComponent1.getState(), "Component 1 state should be IN_PROGRESS.");
        assertEquals(ProcessState.IN_PROGRESS, mockComponent2.getState(), "Component 2 state should be IN_PROGRESS.");
    }

    @Test
    void testSetModifiedState() {
        dispatcher.addControlComponent(mockComponent1);
        dispatcher.addControlComponent(mockComponent2);

        dispatcher.setEnable(ProcessState.MODIFIED);

        assertEquals(ProcessState.MODIFIED, mockComponent1.getState(), "Component 1 state should be MODIFIED.");
        assertEquals(ProcessState.MODIFIED, mockComponent2.getState(), "Component 2 state should be MODIFIED.");
    }

    @Test
    void testCompositeStatePropagation() {
        DispatcherComponent subDispatcher = new DispatcherComponent(ProcessState.NOT_STARTED);
        MockControlComponent subComponent = new MockControlComponent();

        subDispatcher.addControlComponent(subComponent);
        dispatcher.addControlComponent(subDispatcher);

        dispatcher.setEnable(ProcessState.LOADED);

        assertEquals(ProcessState.NOT_STARTED, subDispatcher.getState(), "SubDispatcher state should remain NOT_STARTED.");
        assertEquals(ProcessState.NOT_STARTED, subComponent.getState(), "SubComponent state should match SubDispatcher's state.");
    }

    private static class MockControlComponent implements ControlComponent {
        private ProcessState state;

        @Override
        public void setEnable(ProcessState state) {
            this.state = state;
        }

        @Override
        public void setDisable(ProcessState state) {
            this.state = state;
        }

        public ProcessState getState() {
            return state;
        }
    }
}
