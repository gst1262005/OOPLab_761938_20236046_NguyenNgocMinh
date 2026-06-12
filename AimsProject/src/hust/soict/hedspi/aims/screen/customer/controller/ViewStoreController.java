package hust.soict.hedspi.aims.screen.customer.controller;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.store.Store;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

import java.io.IOException;

public class ViewStoreController {
    @FXML
    private GridPane gridPane;

    private final Store store;
    private final Cart cart;

    public ViewStoreController(Store store, Cart cart) {
        this.store = store;
        this.cart = cart;
    }

    @FXML
    public void initialize() {
        gridPane.getChildren().clear();
        int col = 0;
        int row = 0;
        for (Media media : store.getItemsInStore()) {
            try {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("../view/Item.fxml"));
                ItemController controller = new ItemController(cart);
                loader.setController(controller);
                AnchorPane pane = loader.load();
                controller.setData(media);
                gridPane.add(pane, col, row);
                col++;
                if (col >= 3) {
                    col = 0;
                    row++;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    void btnViewCartPressed(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("../view/Cart.fxml"));
            CartController cartController = new CartController(store, cart);
            loader.setController(cartController);
            Parent root = loader.load();
            Scene scene = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
