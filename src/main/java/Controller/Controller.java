package Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

public class Controller {

    @FXML
    private TextField input;

    @FXML
    private Text answer;

    public void pressed(ActionEvent e){
        try {
            String text = input.getText();
            int number = Integer.parseInt(text);
            System.out.println("Number: " + number);
            boolean isPrime = true;


            if (number <= 1){
                isPrime = false;
                return;
            }
            else {
                for (int x = 2; x <= Math.sqrt(number); x++){
                    if (number % x == 0){
                        isPrime = false;
                        check(isPrime, number);
                        break;
                    }
                }
                check(isPrime, number);
            }
        }catch (NumberFormatException ex){
            answer.setFill(Color.RED);
            answer.setText("Enter a Valid Number!");
        }
    }

    public void check(boolean prime, int num){
        if (prime){
            answer.setFill(Color.GREEN);
            answer.setText(num + " Is a Prime Number!");
        }else{
            answer.setFill(Color.RED);
            answer.setText(num + " Is Not Prime Number!");
        }
    }

}
