package ch.supsi.project.frontend.composite;

import ch.supsi.project.frontend.model.ProcessState;

import java.util.ArrayList;
import java.util.List;

public abstract class Composite implements ControlComponent {

    private final ProcessState state;
    private final List<ControlComponent> components;

    protected Composite(final ProcessState state) {
        this.state = state;
        components = new ArrayList<>();
    }

    public ProcessState getState() {
        return state;
    }

    public final List<ControlComponent> getComponents() {
        return components;
    }

    public final void addControlComponent(final ControlComponent component) {
        getComponents().add(component);
    }

    public final void removeControlComponent(final ControlComponent component) {
        getComponents().remove(component);
    }

    @Override
    public void setEnable(ProcessState state) {
        for (final ControlComponent component : getComponents()) {
            if(component instanceof Composite composite) {
                state = composite.getState();
            }
            component.setEnable(state);
        }
    }

    @Override
    public void setDisable(ProcessState state) {
        for (final ControlComponent component : getComponents()) {
            if(component instanceof Composite composite) {
                state = composite.getState();
            }
            component.setDisable(state);
        }
    }
}