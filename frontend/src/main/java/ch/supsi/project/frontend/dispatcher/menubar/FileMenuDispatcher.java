package ch.supsi.project.frontend.dispatcher.menubar;

import ch.supsi.project.frontend.command.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.MenuItem;

import java.net.URL;
import java.util.ResourceBundle;

public class FileMenuDispatcher implements Initializable {

    private final NewFileMenuCommand newFileMenuCommand;
    private final OpenFileMenuCommand openFileMenuCommand;
    private final SaveFileMenuCommand saveFileMenuCommand;
    private final SaveFileAsMenuCommand saveFileAsMenuCommand;
    private final QuitMenuCommand quitMenuCommand;

    private @FXML MenuItem fileNew;
    private @FXML MenuItem fileOpen;
    private @FXML MenuItem fileSave;
    private @FXML MenuItem fileSaveAs;
    private @FXML MenuItem fileQuit;

    public FileMenuDispatcher() {
        this.newFileMenuCommand = new NewFileMenuCommand();
        this.openFileMenuCommand = new OpenFileMenuCommand();
        this.saveFileMenuCommand = new SaveFileMenuCommand();
        this.saveFileAsMenuCommand = new SaveFileAsMenuCommand();
        this.quitMenuCommand = new QuitMenuCommand();
    }

    @FXML
    public void newFile(ActionEvent event) {
        newFileMenuCommand.execute();
    }

    @FXML
    public void openFile(ActionEvent event) {
        openFileMenuCommand.execute();
    }

    @FXML
    public void saveFile(ActionEvent event) {
        saveFileMenuCommand.execute();
    }

    @FXML
    public void saveFileAs(ActionEvent event) {
        saveFileAsMenuCommand.execute();
    }

    @FXML
    public void quit(ActionEvent event) {
        quitMenuCommand.execute();
    }



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }


}