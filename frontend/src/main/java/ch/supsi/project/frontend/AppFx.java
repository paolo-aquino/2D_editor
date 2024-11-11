package ch.supsi.project.frontend;

import ch.supsi.project.frontend.controller.*;
import ch.supsi.project.frontend.dispatcher.*;
import ch.supsi.project.frontend.dispatcher.centerpane.ImageViewDispatcher;
import ch.supsi.project.frontend.dispatcher.centerpane.LogHistoryDispatcher;
import ch.supsi.project.frontend.dispatcher.leftpane.*;
import ch.supsi.project.frontend.dispatcher.menubar.*;
import ch.supsi.project.frontend.dispatcher.rigthpane.*;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.model.LocalizationModel;
import ch.supsi.project.frontend.preference.UserPreferences;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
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

    private static final int SIDE_PANE_WIDTH = 180;

    private final UserPreferences userPreferences;
    private final ImageEditor imageEditor;

    private final ImageController imageController;
    private final ImageVisibleController imageVisibleController;
    private final InstructionController instructionController;
    private final PipelineListController pipelineListController;
    private final PipelineViewController pipelineViewController;
    private final LocalizationController localizationController;
    private final UIElementController uiElementController;
    private final LogListController logListController;

    public AppFx() {
        userPreferences = UserPreferences.getInstance();
        LocalizationModel localizationModel = LocalizationModel.getInstance();
        localizationModel.init("i18n.translations", userPreferences.getLocale());
        localizationController = LocalizationController.getInstance();
        localizationController.init(localizationModel);

        imageEditor = ImageEditor.getInstance();
        imageController = new ImageController();
        imageVisibleController = new ImageVisibleController();
        instructionController = new InstructionController();
        pipelineListController = new PipelineListController();
        pipelineViewController = new PipelineViewController();
        uiElementController = new UIElementController();
        logListController = new LogListController();
    }

    @Override
    public void start(Stage stage) throws IOException {
        stage.setMinHeight(600);
        stage.setMinWidth(900);

        BorderPane borderPane = new BorderPane();
        borderPane.setStyle("-fx-background-color: gray");
        Scene scene = new Scene(borderPane, 900, 600);

        MenuBar menuBar = menuBarInit();
        VBox leftPane = leftPaneInit(stage, menuBar);
        StackPane centerPane = centerPaneInit(stage, menuBar);
        VBox rightPane = rightPaneInit(stage, menuBar);

        borderPane.setTop(menuBar);
        borderPane.setLeft(leftPane);
        borderPane.setCenter(centerPane);
        borderPane.setRight(rightPane);

        scene.getStylesheets().add(getStylesheetUrl());

        stage.setTitle("2D Image Editor");
        stage.setScene(scene);
        stage.show();
    }

    private MenuBar menuBarInit() throws IOException {
        MenuBar menuBar = new MenuBar();
        menuBar.setUseSystemMenuBar(true);

        menuBar.getMenus().addAll(
                createMenu("/menubar/filemenu.fxml", localizationController.localize("ui.menu.file"),
                        new FileMenuDispatcher(imageEditor, imageController, localizationController, imageVisibleController, pipelineListController, uiElementController)),
                createMenu("/menubar/editmenu.fxml", localizationController.localize("ui.menu.edit"),
                        new EditMenuDispatcher(imageEditor, imageController, userPreferences, uiElementController, logListController, localizationController)),
                createMenu("/menubar/helpmenu.fxml", localizationController.localize("ui.menu.help"),
                        new HelpMenuDispatcher(localizationController))
        );

        return menuBar;
    }

    private VBox leftPaneInit(final Stage stage, final MenuBar menuBar) throws IOException {
        VBox leftPane = new VBox();
        leftPane.prefHeightProperty().bind(stage.heightProperty().subtract(menuBar.heightProperty()));
        leftPane.setPrefWidth(SIDE_PANE_WIDTH);
        leftPane.setMaxWidth(SIDE_PANE_WIDTH);

        leftPane.setStyle(DARK_STYLE + ";" + BORDER_STYLE);
        leftPane.setAlignment(Pos.TOP_CENTER);
        leftPane.setSpacing(20);

        HBox toolbar = loadFXML(
                "/leftpane/toolbar.fxml",
                new ToolbarDispatcher(imageEditor, imageController, instructionController, localizationController),
                HBox.class
        );
        toolbar.setAlignment(Pos.CENTER);

        VBox instructionBox = loadFXML(
                "/leftpane/instruction.fxml",
                new InstructionDispatcher(instructionController, pipelineListController, uiElementController, localizationController),
                VBox.class
        );
        instructionBox.setAlignment(Pos.CENTER);

        leftPane.getChildren().addAll(toolbar, instructionBox);

        return leftPane;
    }

    private StackPane centerPaneInit(final Stage stage, final MenuBar menuBar) throws IOException {
        StackPane stackPane = new StackPane();
        stackPane.setAlignment(Pos.CENTER);

        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);

        RowConstraints bottomRow = new RowConstraints();
        bottomRow.setMinHeight(5);
        bottomRow.setPrefHeight(5);
        bottomRow.setMaxHeight(300);

        RowConstraints topRow = new RowConstraints();
        topRow.prefHeightProperty().bind(stage.heightProperty().subtract(menuBar.heightProperty()));
        gridPane.getRowConstraints().addAll(topRow, bottomRow);

        StackPane imagePane = loadFXML(
                "/centerpane/imageview.fxml",
                new ImageViewDispatcher(imageController, imageVisibleController, localizationController),
                StackPane.class,
                node -> node.setStyle("-fx-background-color: gray;")
        );

        VBox vBox = new VBox();
        vBox.setAlignment(Pos.TOP_CENTER);
        vBox.setStyle(DARK_STYLE + ";" + BORDER_STYLE);
        vBox.setPrefWidth(300);

        Pane resizableLine = new Pane();
        resizableLine.setMaxWidth(vBox.prefWidthProperty().get());
        resizableLine.setStyle(DARK_STYLE + ";" + BORDER_STYLE); // Styling for visibility
        vBox.getChildren().addAll(resizableLine);

        VBox logBox = loadFXML(
                "/centerpane/logHistory.fxml",
                new LogHistoryDispatcher(logListController),
                VBox.class,
                node -> node.setStyle("-fx-background-color: gray;")
        );

        vBox.getChildren().addAll(logBox);

        // Add the VBox to the grid (on row 1)
        gridPane.add(imagePane, 0, 0);
        gridPane.add(vBox, 0, 1);

        resizableLine.setOnMouseEntered(event -> {
            resizableLine.setCursor(Cursor.N_RESIZE);
        });

        resizableLine.setOnMouseDragged(event -> {
            // Calculate the new height relative to the grid
            double newHeight = event.getSceneY() - gridPane.localToScene(gridPane.getBoundsInLocal()).getMinY();
            double totalHeight = stage.getHeight();

            // Ensure the height remains within bounds
            if (newHeight > 0 && newHeight < totalHeight - bottomRow.getMinHeight()) {
                bottomRow.setPrefHeight(totalHeight - newHeight); // Adjust the bottom row's height
            }
        });

        resizableLine.setOnMouseReleased(event -> resizableLine.setCursor(Cursor.DEFAULT));

        stackPane.getChildren().add(gridPane);

        return stackPane;
    }

    private VBox rightPaneInit(final Stage stage, final MenuBar menuBar) throws IOException {
        VBox rightPane = new VBox();
        rightPane.prefHeightProperty().bind(stage.heightProperty().subtract(menuBar.heightProperty()));
        rightPane.setPrefWidth(SIDE_PANE_WIDTH);
        rightPane.setMaxWidth(SIDE_PANE_WIDTH);

        rightPane.setStyle(DARK_STYLE + ";" + BORDER_STYLE);
        rightPane.setAlignment(Pos.TOP_CENTER);

        addSpacing(rightPane, 10);

        VBox historyList = loadFXML(
                "/rigthpane/historyList.fxml",
                new PipelineListDispatcher(pipelineListController, pipelineViewController),
                VBox.class
        );

        HBox historyButton = loadFXML(
                "/rigthpane/historyButton.fxml",
                new HistoryButtonDispatcher(pipelineViewController, localizationController),
                HBox.class
        );
        historyButton.setAlignment(Pos.CENTER);

        VBox runButton = loadFXML(
                "/rigthpane/runButton.fxml",
                new RunButtonDispatcher(pipelineListController, imageController, imageEditor, uiElementController, logListController),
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

    private String getStylesheetUrl() {
        return Objects.requireNonNull(
                AppFx.class.getResource("/menubar/menuStyle.css")
        ).toExternalForm();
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