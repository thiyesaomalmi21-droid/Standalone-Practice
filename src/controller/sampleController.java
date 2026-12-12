package controller;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class sampleController {
    public Button addbtn;
    public TextField txtName;

    public void addName(ActionEvent actionEvent) {
        System.out.print(txtName.getText());
    }
}
