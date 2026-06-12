package hust.soict.hedspi.test.screen.customer.store;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.media.Track;
import hust.soict.hedspi.aims.screen.customer.controller.ViewStoreController;
import hust.soict.hedspi.aims.store.Store;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TestViewStoreScreen extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        Store store = new Store();
        Cart cart = new Cart();

        store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        store.addMedia(new Book(1, "Effective Java", "Education", 35.5f));
        CompactDisc cd = new CompactDisc(2, "Top Hits", "Music", 20.0f, 0, "Producer", "Artist B");
        cd.addTrack(new Track("Track A", 150));
        cd.addTrack(new Track("Track B", 210));
        store.addMedia(cd);

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/hust/soict/hedspi/aims/screen/customer/view/Store.fxml"));
        ViewStoreController controller = new ViewStoreController(store, cart);
        loader.setController(controller);
        Parent root = loader.load();

        Scene scene = new Scene(root);
        primaryStage.setTitle("Test View Store Screen");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
