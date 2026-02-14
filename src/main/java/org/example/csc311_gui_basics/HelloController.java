package org.example.csc311_gui_basics;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

import java.net.URL;
import java.util.Objects;
import java.util.ResourceBundle;

public class HelloController {

    @FXML
    private Button button;

    @FXML
    private ImageView img;

    @FXML
    private Label name;

    @FXML
    private WebView web;

    @FXML
    void click(ActionEvent event) {
        web.getEngine().load("https://www.google.com/?zx=1771076060960&no_sw_cr=1");
    }

}