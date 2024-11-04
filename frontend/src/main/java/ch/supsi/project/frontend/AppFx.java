package ch.supsi.project.frontend;

//backend
import ch.supsi.project.backend.Controller.*;

import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.dispatcher.centerpane.ImageViewDispatcher;
import ch.supsi.project.frontend.dispatcher.leftpane.ButtonPaneDispatcher;
import ch.supsi.project.frontend.dispatcher.menubar.EditMenuDispatcher;
import ch.supsi.project.frontend.dispatcher.menubar.FileMenuDispatcher;
import ch.supsi.project.frontend.dispatcher.menubar.HelpMenuDispatcher;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.preference.UserPreferences;
import javafx.application.Application;
import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.stage.Popup;
import javafx.stage.Stage;

import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

public class AppFx extends Application {
    private final UserPreferences userPreferences;
    private final ImageEditor imageEditor;
    private final ImageController imageController;

    private final EditControllerInterface editController;
    private final LoadSaveControllerInterface loadSaveController;
    private final UndoControllerInterface undoController;

    public AppFx() {
        userPreferences = UserPreferences.getInstance();
        imageEditor = ImageEditor.getInstance();
        imageController = new ImageController();

        editController = EditController.getInstance();
        loadSaveController = LoadSaveController.getInstance();
        undoController = UndoController.getInstance();
    }

    @Override
    public void start(Stage stage) throws Exception {
        System.out.println("START");
        BorderPane borderPane = new BorderPane();

        StackPane imageView = imageViewInit();
        MenuBar menuBar = menuBarInit();

        VBox leftPane = leftPaneInit();
        VBox rightPane = rigthPaneInit();

        borderPane.setTop(menuBar);
        borderPane.setLeft(leftPane);
        borderPane.setCenter(imageView);
        borderPane.setRight(rightPane);

        Scene scene = new Scene(borderPane,800,600);
        scene.getStylesheets().add(Objects.requireNonNull(AppFx.class.getResource("/menubar/menuStyle.css")).toExternalForm());

        stage.setTitle("2D Image Editor");
        stage.setResizable(true);
        stage.setScene(scene);

        stage.show();
    }

    private StackPane imageViewInit() throws IOException {
        FXMLLoader imageViewLoader = new FXMLLoader(AppFx.class.getResource("/centerpane/imageview.fxml")); // Update the path
        imageViewLoader.setController(new ImageViewDispatcher(imageController)); // Set the controller

        StackPane stackPane = imageViewLoader.load();
        //stackPane.setStyle("-fx-background-color: gray;"); // Set background to gray

        return stackPane;
    }


    private VBox rigthPaneInit() {
        VBox rigthPane = new VBox();
        rigthPane.setStyle("-fx-background-color: #3b3b3b; -fx-border-width: 1px; -fx-border-radius: 10px; -fx-background-radius: 10px; -fx-border-style: solid;");
        rigthPane.setAlignment(Pos.TOP_CENTER);
        rigthPane.setFillWidth(true);
        rigthPane.setSpacing(20);

        // Add initial space
        Region spacer = new Region();
        spacer.setPrefHeight(10);
        rigthPane.getChildren().add(spacer);

        // Create an HBox to merge TextField and Button
        HBox comboBoxLike = new HBox();
        comboBoxLike.setStyle("-fx-background-color: gray; -fx-padding: 0; -fx-spacing: 0;"); // Style for HBox

        // Create a TextField and Button to mimic ComboBox behavior
        TextField comboBoxLikeField = new TextField("history"); // Set initial value
        comboBoxLikeField.setStyle("-fx-background-color: transparent; -fx-padding: 1px 1px 1px 1px; -fx-border-width: 0;"); // Make the TextField background transparent
        comboBoxLikeField.setEditable(false); // Make the TextField non-editable

        Button dropdownButton = new Button("▼");
        dropdownButton.setStyle("-fx-background-color: gray; -fx-border-width: 0; -fx-padding: 0;"); // Match button style
        dropdownButton.setPrefHeight(comboBoxLikeField.getPrefHeight()); // Set height
        dropdownButton.setPrefWidth(20); // Set fixed width for dropdown button

        comboBoxLike.getChildren().addAll(comboBoxLikeField, dropdownButton); // Add both to HBox
        rigthPane.getChildren().add(comboBoxLike); // Add the merged component to VBox

        // Create the Popup and ListView
        Popup popup = new Popup();
        ListView<String> listView = new ListView<>();
        listView.getItems().addAll("Image Editor", "Image Editor2");

        // Bind ListView width to the VBox's width
        listView.prefWidthProperty().bind(rigthPane.widthProperty());

        // Set the preferred height of the ListView based on the number of items
        float itemHeight = 24.4f; // Set the height for each item
        listView.setPrefHeight(listView.getItems().size() * itemHeight);

        // Enable drag-and-drop functionality
        listView.setOnDragDetected(event -> {
            int index = listView.getSelectionModel().getSelectedIndex();
            if (index >= 0) {
                String selectedItem = listView.getItems().get(index);
                Dragboard db = listView.startDragAndDrop(TransferMode.MOVE);
                ClipboardContent content = new ClipboardContent();
                content.putString(selectedItem);
                db.setContent(content);
                event.consume();
            }
        });

        listView.setOnDragOver(event -> {
            if (event.getGestureSource() != listView && event.getDragboard().hasString()) {
                event.acceptTransferModes(TransferMode.MOVE);
            }
            event.consume();
        });

        listView.setOnDragDropped(event -> {
            Dragboard db = event.getDragboard();
            boolean success = false;
            if (db.hasString()) {
                String draggedItem = db.getString();
                int targetIndex = listView.getSelectionModel().getSelectedIndex();
                if (targetIndex >= 0) {
                    listView.getItems().remove(draggedItem);
                    listView.getItems().add(targetIndex, draggedItem);
                } else {
                    listView.getItems().add(draggedItem); // Add to the end if no selection
                }
                success = true;
            }
            event.setDropCompleted(success);
            event.consume();
        });

        // Configure ListView in the popup
        listView.setOnMouseClicked(event -> {
            popup.hide(); // Close the popup when an item is selected
        });

        popup.getContent().add(listView);

        // Spacer for button adjustment
        Region buttonSpacer = new Region();
        buttonSpacer.setPrefHeight(0); // Initially set height to 0
        rigthPane.getChildren().add(buttonSpacer); // Add spacer to VBox

        Button runButton = new Button("Run");
        runButton.setStyle("-fx-background-color: green; -fx-text-fill: white; -fx-font-weight: bold;");
        runButton.setPrefWidth(100);
        rigthPane.getChildren().add(runButton);

        // Toggle popup visibility when the dropdown button is clicked
        dropdownButton.setOnAction(event -> {
            if (!popup.isShowing()) {
                // Position popup below the TextField
                popup.show(comboBoxLikeField, comboBoxLikeField.localToScreen(comboBoxLikeField.getBoundsInLocal()).getMinX(),
                        comboBoxLikeField.localToScreen(comboBoxLikeField.getBoundsInLocal()).getMaxY());

                // Adjust the spacer height when popup is shown
                buttonSpacer.setPrefHeight(comboBoxLikeField.getBoundsInLocal().getMaxY()); // Adjust height based on your design or the height of the popup

            } else {
                popup.hide();
                buttonSpacer.setPrefHeight(0); // Reset spacer height when popup is hidden
            }
        });

        // Prevent the TextField from gaining focus when clicked
        // Prevent event from bubbling up
        comboBoxLikeField.setOnMouseClicked(Event::consume);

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

        // Load the button pane
        URL buttonPaneUrl = AppFx.class.getResource("/leftpane/buttonpane.fxml");
        FXMLLoader loader = new FXMLLoader(buttonPaneUrl);
        loader.setController(new ButtonPaneDispatcher(imageEditor, imageController));
        HBox buttonPane = loader.load(); // Load the FXML content
        leftPane.getChildren().add(buttonPane); // Add button pane to VBox

        // Load the description pane
        URL descriptionPaneUrl = AppFx.class.getResource("/leftpane/descriptionpane.fxml");
        FXMLLoader loader2 = new FXMLLoader(descriptionPaneUrl); // Changed from buttonPaneUrl to descriptionPaneUrl
        Pane descriptionPane = loader2.load(); // Load the FXML content
        leftPane.getChildren().add(descriptionPane); // Add description pane to VBox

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