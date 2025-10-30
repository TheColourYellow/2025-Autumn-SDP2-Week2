package org.example.autumnsdp2week2javafxexample;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.ResourceBundle;

public class HelloController {
    @FXML private Label welcomeText;
    @FXML private Label timeLabel;

    @FXML private Label weightText;
    @FXML private TextField weightValue;
    @FXML private Label heightText;
    @FXML private TextField heightValue;
    @FXML private Button calculateButton;
    @FXML private Label bmiResult;


    @FXML private Button englishLanguageButton;
    @FXML private Button finnishLanguageButton;
    @FXML private Button swedishLanguageButton;
    @FXML private Button frenchLanguageButton;
    @FXML private Button vietnameseLanguageButton;

    private ResourceBundle re;
    private double bmi;

    @FXML
    public void initialize() {
        setLanguage("en", "UK");

    }

    private void setLanguage(String language, String country) {
        Locale locale = new Locale(language, country);
        re = ResourceBundle.getBundle("LanguagesBundle", locale);
        englishLanguageButton.setText(re.getString("englishButton.text"));
        finnishLanguageButton.setText(re.getString("finnishButton.text"));
        swedishLanguageButton.setText(re.getString("swedishButton.text"));
        frenchLanguageButton.setText(re.getString("frenchButton.text"));
        vietnameseLanguageButton.setText(re.getString("vietnameseButton.text"));
        welcomeText.setText(re.getString("label.text"));
        calculateButton.setText(re.getString("calculateButton.text"));
        weightText.setText(re.getString("weightText.text"));
        heightText.setText(re.getString("heightText.text"));
        if (!bmiResult.getText().isEmpty()) {
            bmiResult.setText(re.getString("bmiResult.text") + " " + String.format("%.2f", bmi));
        }


        updateTime(language, country);
    }

    public void onEnglishClick(ActionEvent event) {
        setLanguage("en", "UK");
    }
    public void onFinnishClick(ActionEvent event) {
        setLanguage("fi", "FI");
    }
    public void onFrenchClick(ActionEvent event) {
        setLanguage("fr", "FR");
    }
    public void onSwedishClick(ActionEvent event) {
        setLanguage("sv", "SE");
    }
    public void onVietnameseClick(ActionEvent event) {
        setLanguage("vi", "VN");
    }

    public void calculateBMI() {
        try {
            double weight = Double.parseDouble(weightValue.getText());
            double height = Double.parseDouble(heightValue.getText());
            height = height / 100;
            bmi = weight / (height * height);
            //bmiResult.setText(String.format("%.2f", bmi));
            bmiResult.setText(re.getString("bmiResult.text") + " " + String.format("%.2f", bmi));
        }
        catch (NumberFormatException e) {
            bmiResult.setText(re.getString("errorText.text"));
        }

    }

    private void updateTime(String language, String country) {
        String zoneID;

        switch (country) {
            case "UK":
                zoneID = "Europe/London";
                break;
            case "FI":
                zoneID = "Europe/Helsinki";
                break;
            case "FR":
                zoneID = "Europe/Paris";
                break;
            case "SE":
                zoneID = "Europe/Stockholm";
                break;
            case "VN":
                zoneID = "Asia/Ho_Chi_Minh";
                break;
            default:
                zoneID = "UTC";
        }
        ZonedDateTime zonedDateTime = ZonedDateTime.now(ZoneId.of(zoneID));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss - zzzz", Locale.ENGLISH);
        //timeLabel.setText("Current time in " + zoneID + ": " + zonedDateTime.format(formatter));
        timeLabel.setText(zoneID + " " + zonedDateTime.format(formatter));
    }




    }
