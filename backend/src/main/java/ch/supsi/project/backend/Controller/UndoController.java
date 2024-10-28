package ch.supsi.project.backend.Controller;

public class UndoController extends Controller implements UndoControllerInterface{
    private static UndoController instance;

    private UndoController() {
    }
    public static UndoController getInstance() {
        if (instance == null) {
            instance = new UndoController();
        }
        return instance;
    }

}
