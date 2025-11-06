package org.example.autumnsdp2week2javafxexample;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.text.DecimalFormat;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;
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

    private Map<String, String> localizedStrings;

    @FXML
    public void initialize() {
        setLanguage(new Locale("en", "UK"));
    }

    private void setLanguage(Locale locale) {
        bmiResult.setText("");
        localizedStrings = LocalisationService.getLocalizedStrings(locale);
        /*
        englishLanguageButton.setText(re.getString("englishButton.text"));
        finnishLanguageButton.setText(re.getString("finnishButton.text"));
        swedishLanguageButton.setText(re.getString("swedishButton.text"));
        frenchLanguageButton.setText(re.getString("frenchButton.text"));
        vietnameseLanguageButton.setText(re.getString("vietnameseButton.text"));
        welcomeText.setText(re.getString("label.text"));
        calculateButton.setText(re.getString("calculateButton.text"));

         */
        weightText.setText(localizedStrings.getOrDefault("weight", "Weight"));
        heightText.setText(localizedStrings.getOrDefault("height", "Height"));

        //updateTime(language, country);
    }

    public void onEnglishClick(ActionEvent event) {
        setLanguage(new Locale("en", "UK"));
    }
    public void onFinnishClick(ActionEvent event) {
        setLanguage(new Locale("fi", "FI"));
    }
    public void onFrenchClick(ActionEvent event) {
        setLanguage(new Locale("fr", "FR"));
    }
    public void onUrduClick(ActionEvent event) {setLanguage(new Locale("ur", "PK"));}
    public void onVietnameseClick(ActionEvent event) {
        setLanguage(new Locale("vi", "VN"));
    }

    public void calculateBMI() {
        try {
            double weight = Double.parseDouble(weightValue.getText());
            double height = Double.parseDouble(heightValue.getText());
            height = height / 100;
            bmi = weight / (height * height);
            DecimalFormat df = new DecimalFormat("#0.00");
            bmiResult.setText(localizedStrings.getOrDefault("result", "Your BMI is") + " " + df.format(bmi));

            // Save to database
            String language = Locale.getDefault().getLanguage(); // or store current locale
            BMIResultService.saveResult(weight, height, bmi, language);
        }
        catch (NumberFormatException e) {
            bmiResult.setText(localizedStrings.getOrDefault("invalid", "Invalid input"));
        }

    }

    /*
    private void updateTime(Locale locale) {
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
    }*/




    }
