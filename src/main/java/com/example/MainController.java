package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TextField aSideField;

    @FXML
    private TextField areaField;

    @FXML
    private TextField bSideField;

    @FXML
    private TextField cSideField;

    @FXML
    void onClickCalcButton(ActionEvent event) {
        startCalc();
    }
    void startCalc(){
        double aside = Double.parseDouble(aSideField.getText());
        double bside = Double.parseDouble(bSideField.getText());
        double cside = Double.parseDouble(cSideField.getText());

        double area = Triangle.areaCalc(aside, bside, cside);

        areaField.setText(Double.toString(area));

        String line = makeLine(aside,bside,cside,area);
        Storage.WriteFile(line);
    }
    String makeLine(double aside,double bside,double cside,double area){
        return aside + ":" + bside + ":" + cside + ":" + area + "\n";
    }
}
