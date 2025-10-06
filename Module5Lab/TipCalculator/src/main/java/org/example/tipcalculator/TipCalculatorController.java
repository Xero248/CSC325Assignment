package org.example.tipcalculator;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class TipCalculatorController {

    private static final NumberFormat currency = NumberFormat.getCurrencyInstance();

    @FXML private TextField amountTextField;
    @FXML private Label     tipPercentageLabel;
    @FXML private Slider    tipPercentageSlider;
    @FXML private TextField tipTextField;
    @FXML private TextField totalTextField;

    @FXML
    public void initialize() {
        currency.setRoundingMode(RoundingMode.HALF_UP);

        tipPercentageLabel.textProperty().bind(
                Bindings.format("%.0f%%", tipPercentageSlider.valueProperty())
        );

        amountTextField.textProperty().addListener((obs, oldV, newV) -> recalc());
        tipPercentageSlider.valueProperty().addListener((obs, oldV, newV) -> recalc());

        recalc();
    }

    private void recalc() {
        String raw = amountTextField.getText();
        if (raw == null || raw.trim().isEmpty()) {
            clearOutputs();
            return;
        }

        try {
            String sanitized = raw.replaceAll("[,$\\s]", "");
            BigDecimal amount = new BigDecimal(sanitized);

            BigDecimal pct = BigDecimal
                    .valueOf(tipPercentageSlider.getValue())
                    .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);

            BigDecimal tip   = amount.multiply(pct);
            BigDecimal total = amount.add(tip);

            tipTextField.setText(currency.format(tip));
            totalTextField.setText(currency.format(total));
        } catch (Exception ex) {
            clearOutputs();
        }
    }

    private void clearOutputs() {
        tipTextField.setText("");
        totalTextField.setText("");
    }
}
