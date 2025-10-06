package org.example.colorchooser;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.converter.NumberStringConverter;

public class ColorChooserController {
    @FXML private Slider redSlider;
    @FXML private Slider greenSlider;
    @FXML private Slider blueSlider;
    @FXML private Slider alphaSlider;

    @FXML private TextField redTextField;
    @FXML private TextField greenTextField;
    @FXML private TextField blueTextField;
    @FXML private TextField alphaTextField;

    @FXML private Rectangle colorRectangle;

    @FXML
    public void initialize() {
        NumberStringConverter intConverter  = new NumberStringConverter("0");
        NumberStringConverter dblConverter  = new NumberStringConverter("0.##");

        Bindings.bindBidirectional(redTextField.textProperty(),   redSlider.valueProperty(),   intConverter);
        Bindings.bindBidirectional(greenTextField.textProperty(), greenSlider.valueProperty(), intConverter);
        Bindings.bindBidirectional(blueTextField.textProperty(),  blueSlider.valueProperty(),  intConverter);
        Bindings.bindBidirectional(alphaTextField.textProperty(), alphaSlider.valueProperty(), dblConverter);

        redSlider.setSnapToTicks(true);
        greenSlider.setSnapToTicks(true);
        blueSlider.setSnapToTicks(true);

        colorRectangle.fillProperty().bind(
                Bindings.createObjectBinding(
                        () -> Color.rgb(
                                (int) Math.round(redSlider.getValue()),
                                (int) Math.round(greenSlider.getValue()),
                                (int) Math.round(blueSlider.getValue()),
                                clamp01(alphaSlider.getValue())
                        ),
                        redSlider.valueProperty(),
                        greenSlider.valueProperty(),
                        blueSlider.valueProperty(),
                        alphaSlider.valueProperty()
                )
        );
    }

    private double clamp01(double v) {
        return v < 0 ? 0 : (v > 1 ? 1 : v);
    }
}
