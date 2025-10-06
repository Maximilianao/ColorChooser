package max.colorchooser;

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

    public void initialize() {
        // Bind sliders and textfields bidirectionally using NumberStringConverter
        redTextField.textProperty().bindBidirectional(redSlider.valueProperty(), new NumberStringConverter("#0"));
        greenTextField.textProperty().bindBidirectional(greenSlider.valueProperty(), new NumberStringConverter("#0"));
        blueTextField.textProperty().bindBidirectional(blueSlider.valueProperty(), new NumberStringConverter("#0"));
        alphaTextField.textProperty().bindBidirectional(alphaSlider.valueProperty(), new NumberStringConverter("#0.00"));

        // Update rectangle color whenever any slider changes
        redSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateColor());
        greenSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateColor());
        blueSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateColor());
        alphaSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateColor());

        // Initialize rectangle color
        updateColor();
    }

    private void updateColor() {
        int red = (int) redSlider.getValue();
        int green = (int) greenSlider.getValue();
        int blue = (int) blueSlider.getValue();
        double alpha = alphaSlider.getValue();

        colorRectangle.setFill(Color.rgb(red, green, blue, alpha));
    }
}
