package org.example.autumnsdp2week2javafxexample;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.ResourceBundle;

public class HelloController {
    @FXML private Label welcomeText;
    @FXML private Label timeLabel;

    @FXML private Button button1;
    @FXML private Button button2;
    @FXML private Button button3;
    @FXML private Button button4;

    private ResourceBundle re;

    @FXML
    public void initialize() {
        setLanguage("en", "UK");

    }

    private void setLanguage(String language, String country) {
        Locale locale = new Locale(language, country);
        re = ResourceBundle.getBundle("LanguagesBundle", locale);
        button1.setText(re.getString("button1.text"));
        button2.setText(re.getString("button2.text"));
        button3.setText(re.getString("button3.text"));
        button4.setText(re.getString("button4.text"));
        welcomeText.setText(re.getString("label.text"));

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
            default:
                zoneID = "UTC";
        }
        ZonedDateTime zonedDateTime = ZonedDateTime.now(ZoneId.of(zoneID));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss - zzzz", Locale.ENGLISH);
        //timeLabel.setText("Current time in " + zoneID + ": " + zonedDateTime.format(formatter));
        timeLabel.setText(zoneID + " " + zonedDateTime.format(formatter));

    }




    }
