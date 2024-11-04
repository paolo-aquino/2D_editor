package ch.supsi.project.frontend;

import ch.supsi.project.frontend.controller.*;
import ch.supsi.project.frontend.dispatcher.*;
import ch.supsi.project.frontend.dispatcher.centerpane.ImageViewDispatcher;
import ch.supsi.project.frontend.dispatcher.leftpane.*;
import ch.supsi.project.frontend.dispatcher.menubar.*;
import ch.supsi.project.frontend.dispatcher.rigthpane.*;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.preference.UserPreferences;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;
import java.util.function.Consumer;

public class AppFx extends Application {
    private static final String DARK_STYLE = "-fx-background-color: #3b3b3b;";
    private static final String BORDER_STYLE = "-fx-border-width: 1px; -fx-border-radius: 10px; " +
            "-fx-background-radius: 10px; -fx-border-style: solid;";

    private final UserPreferences userPreferences;
    private final ImageEditor imageEditor;
    private final ImageController imageController;
    private final InstructionController instructionController;
    private final ListViewController listViewController;

    public AppFx() {
        userPreferences = UserPreferences.getInstance();
        imageEditor = ImageEditor.getInstance();
        imageController = new ImageController();
        instructionController = new InstructionController();
        listViewController = new ListViewController();
    }

    @Override
    public void start(Stage stage) throws IOException {
        BorderPane borderPane = new BorderPane();
        borderPane.setStyle("-fx-background-color: gray");

        borderPane.setTop(menuBarInit());
        borderPane.setLeft(leftPaneInit());
        borderPane.setCenter(imageViewInit());
        borderPane.setRight(rightPaneInit());

        Scene scene = new Scene(borderPane, 800, 600);
        scene.getStylesheets().add(getStylesheetUrl());

        stage.setTitle("2D Image Editor");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    private String getStylesheetUrl() {
        return Objects.requireNonNull(
                AppFx.class.getResource("/menubar/menuStyle.css")
        ).toExternalForm();
    }

    private StackPane imageViewInit() throws IOException {
        return loadFXML(
                "/centerpane/imageview.fxml",
                new ImageViewDispatcher(imageController),
                StackPane.class,
                node -> node.setStyle("-fx-background-color: gray;")
        );
    }

    private VBox rightPaneInit() throws IOException {
        VBox rightPane = new VBox();
        rightPane.setStyle(DARK_STYLE + ";" + BORDER_STYLE);
        rightPane.setAlignment(Pos.TOP_CENTER);
        rightPane.setMaxWidth(150);

        addSpacing(rightPane, 10);

        HBox historyButton = loadFXML(
                "/rigthpane/historyButton.fxml",
                new HistoryButtonDispatcher(),
                HBox.class
        );

        VBox historyList = loadFXML(
                "/rigthpane/historyList.fxml",
                new HistoryListDispatcher(listViewController),
                VBox.class
        );
        historyList.prefWidthProperty().bind(rightPane.widthProperty());

        VBox runButton = loadFXML(
                "/rigthpane/runButton.fxml",
                new RunButtonDispatcher(listViewController, imageController),
                VBox.class
        );
        runButton.setAlignment(Pos.CENTER);

        rightPane.getChildren().addAll(
                historyButton,
                historyList,
                createSpacer(20),
                runButton
        );

        return rightPane;
    }

    private MenuBar menuBarInit() throws IOException {
        MenuBar menuBar = new MenuBar();
        menuBar.setUseSystemMenuBar(true);

        menuBar.getMenus().addAll(
                createMenu("/menubar/filemenu.fxml", "File",
                        new FileMenuDispatcher(imageEditor, imageController)),
                createMenu("/menubar/editmenu.fxml", "Edit",
                        new EditMenuDispatcher(imageEditor, imageController)),
                createMenu("/menubar/helpmenu.fxml", "Help",
                        new HelpMenuDispatcher())
        );

        return menuBar;
    }

    private VBox leftPaneInit() throws IOException {
        VBox leftPane = new VBox();
        leftPane.setStyle(DARK_STYLE + ";" + BORDER_STYLE);
        leftPane.setAlignment(Pos.TOP_CENTER);
        leftPane.setFillWidth(true);
        leftPane.setSpacing(20);

        HBox toolbar = loadFXML(
                "/leftpane/toolbar.fxml",
                new ToolbarDispatcher(imageEditor, imageController, instructionController),
                HBox.class
        );

        VBox instructionBox = loadFXML(
                "/leftpane/instruction.fxml",
                new InstructionDispatcher(instructionController, listViewController),
                VBox.class
        );
        instructionBox.setAlignment(Pos.CENTER);

        leftPane.getChildren().addAll(toolbar, instructionBox);

        return leftPane;
    }

    private Menu createMenu(String fxmlPath, String menuTitle, DispatcherHandler controller)
            throws IOException {
        Menu menu = loadFXML(fxmlPath, controller, Menu.class);
        menu.setText(menuTitle);
        return menu;
    }

    private <T> T loadFXML(String fxmlPath, Object controller, Class<T> type) throws IOException {
        return loadFXML(fxmlPath, controller, type, null);
    }

    private <T> T loadFXML(String fxmlPath, Object controller, Class<T> type,
                           Consumer<T> postProcessor) throws IOException {
        URL resource = AppFx.class.getResource(fxmlPath);
        if (resource == null) {
            throw new IOException("FXML file not found: " + fxmlPath);
        }

        FXMLLoader loader = new FXMLLoader(resource);
        loader.setController(controller);
        T node = loader.load();

        if (postProcessor != null) {
            postProcessor.accept(node);
        }

        return node;
    }

    private void addSpacing(VBox container, double height) {
        container.getChildren().add(createSpacer(height));
    }

    private Region createSpacer(double height) {
        Region spacer = new Region();
        spacer.setPrefHeight(height);
        return spacer;
    }

    public static void main(String[] args) {
        launch(args);
    }
}