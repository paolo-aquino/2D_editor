package ch.supsi.project.frontend;

import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.InstructionController;
import ch.supsi.project.frontend.controller.ListViewController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.dispatcher.centerpane.ImageViewDispatcher;
import ch.supsi.project.frontend.dispatcher.leftpane.InstructionDispatcher;
import ch.supsi.project.frontend.dispatcher.leftpane.ToolbarDispatcher;
import ch.supsi.project.frontend.dispatcher.menubar.EditMenuDispatcher;
import ch.supsi.project.frontend.dispatcher.menubar.FileMenuDispatcher;
import ch.supsi.project.frontend.dispatcher.menubar.HelpMenuDispatcher;
import ch.supsi.project.frontend.dispatcher.rigthpane.HistoryButtonDispatcher;
import ch.supsi.project.frontend.dispatcher.rigthpane.HistoryListDispatcher;
import ch.supsi.project.frontend.dispatcher.rigthpane.RunButtonDispatcher;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.preference.UserPreferences;
import javafx.application.Application;

import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;

import javafx.scene.layout.*;

import javafx.stage.Stage;


import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

public class AppFx extends Application {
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
    public void start(Stage stage) throws Exception {
        System.out.println("START");
        BorderPane borderPane = new BorderPane();
        borderPane.setStyle("-fx-background-color:gray");

        MenuBar menuBar = menuBarInit();
        VBox leftPane = leftPaneInit();
        StackPane imageView = imageViewInit();
        VBox rightPane = rigthPaneInit();

        borderPane.setTop(menuBar);
        borderPane.setLeft(leftPane);
        borderPane.setCenter(imageView);
        borderPane.setRight(rightPane);

        Scene scene = new Scene(borderPane,800,600);
        scene.getStylesheets().add(Objects.requireNonNull(AppFx.class.getResource("/menubar/menuStyle.css")).toExternalForm());

        stage.setTitle("2D Image Editor");
        stage.setResizable(false);
        stage.setScene(scene);

        stage.show();
    }

    private StackPane imageViewInit() throws IOException {
        FXMLLoader imageViewLoader = new FXMLLoader(AppFx.class.getResource("/centerpane/imageview.fxml")); // Update the path
        imageViewLoader.setController(new ImageViewDispatcher(imageController)); // Set the controller

        StackPane stackPane = imageViewLoader.load();
        stackPane.setStyle("-fx-background-color: gray;"); // Set background to gray

        return stackPane;
    }


    private VBox rigthPaneInit() throws IOException {
        VBox rigthPane = new VBox();
        rigthPane.setStyle("-fx-background-color: #3b3b3b; -fx-border-width: 1px; -fx-border-radius: 10px; -fx-background-radius: 10px; -fx-border-style: solid;");
        rigthPane.setAlignment(Pos.TOP_CENTER);
        rigthPane.setMaxWidth(150);

        // Add initial space
        Region spacer = new Region();
        spacer.setPrefHeight(10);
        rigthPane.getChildren().add(spacer);

        FXMLLoader historyButtonLoader = new FXMLLoader(AppFx.class.getResource("/rigthpane/historyButton.fxml"));
        historyButtonLoader.setController(new HistoryButtonDispatcher());
        HBox historyButton = historyButtonLoader.load();
        rigthPane.getChildren().add(historyButton);

        FXMLLoader historyListLoader = new FXMLLoader(AppFx.class.getResource("/rigthpane/historyList.fxml"));
        historyListLoader.setController(new HistoryListDispatcher(listViewController));
        VBox historyList = historyListLoader.load();
        historyList.prefWidthProperty().bind(rigthPane.widthProperty());
        rigthPane.getChildren().add(historyList);

        // Add initial space
        Region spacer2 = new Region();
        spacer2.setPrefHeight(20);
        rigthPane.getChildren().add(spacer2);

        FXMLLoader runButtonLoader = new FXMLLoader(AppFx.class.getResource("/rigthpane/runButton.fxml"));
        runButtonLoader.setController(new RunButtonDispatcher(listViewController, imageController));
        VBox runButton = runButtonLoader.load();
        runButton.setAlignment(Pos.CENTER);
        rigthPane.getChildren().add(runButton);

        return rigthPane;
    }

    private MenuBar menuBarInit() throws IOException {
        MenuBar menuBar = new MenuBar();
        menuBar.setUseSystemMenuBar(true);

        menuBar.getMenus().addAll(
                loadMenu("/menubar/filemenu.fxml", "File", new FileMenuDispatcher(imageEditor, imageController)),
                loadMenu("/menubar/editmenu.fxml", "Edit", new EditMenuDispatcher(imageEditor, imageController)),
                loadMenu("/menubar/helpmenu.fxml", "Help", new HelpMenuDispatcher())
        );

        return menuBar;
    }

    private VBox leftPaneInit() throws IOException {
        VBox leftPane = new VBox();
        leftPane.setStyle("-fx-background-color:#3b3b3b; -fx-border-width: 1px 1px 1px 1px;" +
                "-fx-border-radius: 10px; -fx-background-radius: 10px; -fx-border-style: solid;");

        leftPane.setAlignment(Pos.TOP_CENTER);
        leftPane.setFillWidth(true); // Ensure VBox fills the width
        leftPane.setSpacing(20); // Set spacing between child nodes

        // Load the toolbar
        URL toolbarUrl = AppFx.class.getResource("/leftpane/toolbar.fxml");
        FXMLLoader loader = new FXMLLoader(toolbarUrl);
        loader.setController(new ToolbarDispatcher(imageEditor, imageController, instructionController));
        HBox toolbar = loader.load(); // Load the FXML content
        leftPane.getChildren().add(toolbar); // Add button pane to VBox

        // Load the description pane
        URL instructionUrl = AppFx.class.getResource("/leftpane/instruction.fxml");
        FXMLLoader loader2 = new FXMLLoader(instructionUrl);
        loader2.setController(new InstructionDispatcher(instructionController, listViewController));
        VBox instructionBox = loader2.load(); // Load the FXML content
        instructionBox.setAlignment(Pos.CENTER);
        leftPane.getChildren().add(instructionBox); // Add description pane to VBox

        return leftPane;
    }


    private Menu loadMenu(String fxmlPath, String menuTitle, DispatcherHandler controller) throws IOException {
        URL menuFxmlUrl = AppFx.class.getResource(fxmlPath);

        if (menuFxmlUrl == null) {
            throw new IOException("FXML file not found: " + fxmlPath);
        }

        FXMLLoader loader = new FXMLLoader(menuFxmlUrl);
        loader.setController(controller);
        Menu menu = loader.load();
        menu.setText(menuTitle);

        return menu;
    }

    public static void main(String[] args) {
        launch(args);
    }
}