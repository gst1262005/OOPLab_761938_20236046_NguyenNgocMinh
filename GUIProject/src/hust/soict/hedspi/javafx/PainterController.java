package hust.soict.hedspi.javafx;

import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class PainterController {
    @FXML
    private Pane drawingAreaPane;

    @FXML
    private RadioButton radioBtnPen;

    @FXML
    private RadioButton radioBtnEraser;

    private static final Color PEN_COLOR = Color.BLACK;
    private static final Color ERASER_COLOR = Color.WHITE;

    @FXML
    protected void drawingAreaMouseDragged(MouseEvent event) {
        Color color = radioBtnEraser.isSelected() ? ERASER_COLOR : PEN_COLOR;
        Circle circle = new Circle(event.getX(), event.getY(), 4, color);
        drawingAreaPane.getChildren().add(circle);
    }

    @FXML
    protected void clearButtonPressed() {
        drawingAreaPane.getChildren().clear();
    }
}
