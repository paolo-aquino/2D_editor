package ch.supsi.project.backend.Controller;

abstract class Controller {
    protected boolean isInitialized=false;
    public boolean isInitialized() {
        return isInitialized;
    }
}
