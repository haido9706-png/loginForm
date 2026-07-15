package com.example.loginform;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    // Khai báo nhãn logo (Hãy chắc chắn bên file fxml bạn đã đặt fx:id cho Label này là "logo")
    @FXML
    private Label logo;

    @FXML
    private Label haido;


    @Override
    public void initialize(URL url, ResourceBundle rb) {

        DropShadow shadow = new DropShadow(40, Color.valueOf("#4fa3f1"));


        logo.setEffect(shadow);
        DropShadow shadow1 = new DropShadow(20, Color.valueOf("#4fa3f1"));
        haido.setEffect(shadow1);

    }
}