package ch.supsi.project.frontend;

import ch.supsi.project.frontend.dispatcher.menubar.FileMenuDispatcher;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

public class AppFx extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        MenuBar menuBar = MenuBarInit();
        FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(getClass().getResource("/leftpan.fxml")));
        GridPane leftPane = loader.load();


        BorderPane borderPane = new BorderPane();
        borderPane.setTop(menuBar);
        borderPane.setLeft(leftPane);

        Scene scene = new Scene(borderPane,800,600);

        scene.getStylesheets().add(Objects.requireNonNull(AppFx.class.getResource("/menubar/menuStyle.css")).toExternalForm());

        stage.setTitle("2D Image Editor");
        stage.setResizable(true);
        stage.setScene(scene);

        stage.show();
    }

    private static GridPane leftPaneInit() throws IOException {
        GridPane leftPane = new GridPane();

        return leftPane;
    }

    private static MenuBar MenuBarInit() throws IOException {
        MenuBar menuBar = new MenuBar();
        menuBar.setUseSystemMenuBar(true);

        menuBar.getMenus().addAll(
                loadMenu("/menubar/filemenu.fxml", "File"),
                loadMenu("/menubar/editmenu.fxml", "Edit"),
                loadMenu("/menubar/viewmenu.fxml", "View"),
                loadMenu("/menubar/insertmenu.fxml", "Insert"),
                loadMenu("/menubar/formatmenu.fxml", "Format"),
                loadMenu("/menubar/stylesmenu.fxml", "Styles"),
                loadMenu("/menubar/tablemenu.fxml", "Table"),
                loadMenu("/menubar/formmenu.fxml", "Form"),
                loadMenu("/menubar/toolsmenu.fxml", "Tools"),
                loadMenu("/menubar/windowmenu.fxml", "Window"),
                loadMenu("/menubar/helpmenu.fxml", "Help")
        );

        return menuBar;
    }

    private static Menu loadMenu(String fxmlPath, String menuTitle) throws IOException {
        URL menuFxmlUrl = AppFx.class.getResource(fxmlPath);

        if (menuFxmlUrl != null) {
            FXMLLoader loader = new FXMLLoader(menuFxmlUrl);
            loader.setControllerFactory(c -> new FileMenuDispatcher());
            Menu menu = loader.load();
            menu.setText(menuTitle);
            return menu;
        }

        return new Menu(menuTitle);
    }

    public static void main(String[] args) {
        launch(args);
    }
}