package ch.supsi.project.frontend.dispatcher;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.ImageView;

public class ToolbarDispatcher {

    @FXML
    private TextField searchField;

    @FXML
    private Button button1, button2, button3, button4, button5, button6, button7, button8;

    @FXML
    private ToggleButton toggleButton1, toggleButton2, toggleButton3, toggleButton4, toggleButton5, toggleButton6, toggleButton7, toggleButton8;

    @FXML
    private Label label1, label2, label3, label4, label5, label6, label7, label8;

    @FXML
    private ImageView imageView1, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, imageView8;

    @FXML
    private void initialize() {
        // Initialize your toolbar or perform any setup
        setupToggleButtons();
        setupButtons();
    }

    private void setupButtons() {
        // Set up action listeners or logic for the buttons
//        button1.setOnAction(event -> handleButtonAction(1));
//        button2.setOnAction(event -> handleButtonAction(2));
//        button3.setOnAction(event -> handleButtonAction(3));
//        button4.setOnAction(event -> handleButtonAction(4));
//        button5.setOnAction(event -> handleButtonAction(5));
//        button6.setOnAction(event -> handleButtonAction(6));
//        button7.setOnAction(event -> handleButtonAction(7));
//        button8.setOnAction(event -> handleButtonAction(8));
    }

    private void setupToggleButtons() {
        // Set up action listeners for the toggle buttons
//        toggleButton1.setOnAction(event -> handleToggleAction(toggleButton1, 1));
//        toggleButton2.setOnAction(event -> handleToggleAction(toggleButton2, 2));
//        toggleButton3.setOnAction(event -> handleToggleAction(toggleButton3, 3));
//        toggleButton4.setOnAction(event -> handleToggleAction(toggleButton4, 4));
//        toggleButton5.setOnAction(event -> handleToggleAction(toggleButton5, 5));
//        toggleButton6.setOnAction(event -> handleToggleAction(toggleButton6, 6));
//        toggleButton7.setOnAction(event -> handleToggleAction(toggleButton7, 7));
//        toggleButton8.setOnAction(event -> handleToggleAction(toggleButton8, 8));
    }

    private void handleButtonAction(int buttonNumber) {
        System.out.println("Button " + buttonNumber + " clicked!");
        // Implement specific logic for each button click
    }

    private void handleToggleAction(ToggleButton toggleButton, int toggleNumber) {
        if (toggleButton.isSelected()) {
            System.out.println("ToggleButton " + toggleNumber + " is ON");
        } else {
            System.out.println("ToggleButton " + toggleNumber + " is OFF");
        }
        // Implement specific logic for each toggle action
    }
}
