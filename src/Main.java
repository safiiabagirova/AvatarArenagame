import javafx.application.Application;
import javafx.stage.Stage;
import game.ui.GameMenu;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        GameMenu gameMenu = new GameMenu();
        gameMenu.start(stage);
    }
}