package controller;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class sampleController {
    public Button addbtn;
    public TextField txtName;
    public TextField txtAge;
    public TableView table;
    public TableColumn nameColumn;
    public TableColumn ageColumn;

    public void addName(ActionEvent actionEvent) {
        String name=txtName.getText();
        int age=Integer.parse(txtAge.getText());
        Student student=new Student(name,age);
    }
}
