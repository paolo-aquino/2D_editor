package ch.supsi.project.frontend.composite;

import ch.supsi.project.frontend.model.ProcessState;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Component {
    ProcessState condition() default ProcessState.NOT_STARTED;
}