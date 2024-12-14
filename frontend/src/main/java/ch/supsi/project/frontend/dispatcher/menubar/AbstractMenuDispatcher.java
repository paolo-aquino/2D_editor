package ch.supsi.project.frontend.dispatcher.menubar;

import ch.supsi.project.frontend.composite.Component;
import ch.supsi.project.frontend.dispatcher.AbstractDispatcher;
import ch.supsi.project.frontend.model.ProcessState;
import javafx.scene.control.MenuItem;

import java.lang.reflect.Field;

public abstract class AbstractMenuDispatcher extends AbstractDispatcher {
    protected AbstractMenuDispatcher(){
        super();
    }

    protected void updateComponentState(ProcessState state, boolean disable) {
        for (Field field : this.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(Component.class)) {
                Component annotation = field.getAnnotation(Component.class);
                ProcessState condition = annotation.condition();

                if (condition != state)
                    continue;

                try {
                    field.setAccessible(true);
                    MenuItem menuItem = (MenuItem) field.get(this);
                    menuItem.setDisable(disable);
                } catch (IllegalAccessException ignored) {
                }
            }
        }
    }
}