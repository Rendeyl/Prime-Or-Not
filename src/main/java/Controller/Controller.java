package Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField input;

    @FXML
    private Button check;

    public void pressed(ActionEvent e){
        try {
            String text = input.getText();
            int number = Integer.parseInt(text);
            System.out.println("Number: " + number);

        }catch (NumberFormatException ex){
            System.out.println("Please enter a valid integer!");
        }
    }

}
