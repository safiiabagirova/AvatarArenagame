package game.ui;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import game.heroes.*;
import game.ui.GameMap;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class GameMenu extends Application {

    private Stage primaryStage;
    private String loggedInUser = null;
    private Hero selectedHero = null;

    private Text loginStatus;
    private TextField usernameField;
    private PasswordField passwordField;
    private Button loginBtn;
    private Button logoutBtn;
    private Button playBtn;
    private Button storeBtn;
    private Button heroesBtn;
    private Button settingsBtn;
    private Label selectedHeroLabel;

    private Stage heroesViewStage;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        primaryStage.setTitle("Avatar Arena");
        primaryStage.setResizable(false);
        primaryStage.setWidth(1000);
        primaryStage.setHeight(750);

        showMainMenu();
        primaryStage.show();
    }

    private void showMainMenu() {
        // Корневой контейнер с тёмно-синим глянцевым фоном
        VBox root = new VBox(15);
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: radial-gradient(radius 100%, #1a1a4a, #0a0a2a); -fx-padding: 25;");

        // ВЕРХНЯЯ ПАНЕЛЬ: Заголовок + Логин в одной строке
        HBox topPanel = new HBox(30);
        topPanel.setAlignment(Pos.CENTER);
        topPanel.setStyle("-fx-padding: 10 20; -fx-background-color: rgba(0,0,0,0.3); -fx-background-radius: 30;");

        // Заголовок AVATAR ARENA
        Text gameTitle = new Text("AVATAR ARENA");
        try {
            gameTitle.setFont(Font.font("Heinrich Text", 32));
        } catch(Exception e) {
            gameTitle.setFont(Font.font("Verdana", 32));
        }
        gameTitle.setFill(Color.GOLD);
        gameTitle.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.5), 8, 0, 0, 0);");

        // Логин панель (рядом с заголовком)
        HBox loginPanel = new HBox(8);
        loginPanel.setAlignment(Pos.CENTER);

        usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setStyle("-fx-background-radius: 10; -fx-padding: 6; -fx-font-size: 11; -fx-background-color: rgba(255,255,255,0.8); -fx-pref-width: 100;");

        passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setStyle("-fx-background-radius: 10; -fx-padding: 6; -fx-font-size: 11; -fx-background-color: rgba(255,255,255,0.8); -fx-pref-width: 100;");

        loginBtn = createStyledButton("LOGIN");
        loginBtn.setStyle("-fx-background-color: #a8d8ea; -fx-text-fill: #1a1a2e; -fx-font-weight: bold; -fx-font-size: 11px; -fx-background-radius: 12; -fx-padding: 5 12;");
        loginBtn.setOnAction(e -> login());

        logoutBtn = createStyledButton("LOGOUT");
        logoutBtn.setStyle("-fx-background-color: #a8d8ea; -fx-text-fill: #1a1a2e; -fx-font-weight: bold; -fx-font-size: 11px; -fx-background-radius: 12; -fx-padding: 5 12;");
        logoutBtn.setOnAction(e -> logout());
        logoutBtn.setDisable(true);

        loginStatus = new Text("Not logged in");
        loginStatus.setFill(Color.LIGHTGRAY);
        try {
            loginStatus.setFont(Font.font("Archangelsk", 9));
        } catch(Exception e) {
            loginStatus.setFont(Font.font("Verdana", 9));
        }

        loginPanel.getChildren().addAll(usernameField, passwordField, loginBtn, logoutBtn, loginStatus);

        topPanel.getChildren().addAll(gameTitle, loginPanel);

        // Центральная картинка
        Image logoImage = loadImage("game_logo.png");
        ImageView logoView = null;
        if (logoImage != null) {
            logoView = new ImageView(logoImage);
            logoView.setFitWidth(280);
            logoView.setFitHeight(280);
            logoView.setPreserveRatio(true);
            logoView.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.5), 15, 0, 0, 0);");
        }

        // Белая полупрозрачная карточка для кнопок меню
        VBox contentCard = new VBox(15);
        contentCard.setAlignment(Pos.CENTER);
        contentCard.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 25; -fx-padding: 25;");
        contentCard.setMaxWidth(400);

        // Кнопки меню
        HBox menuButtons = new HBox(15);
        menuButtons.setAlignment(Pos.CENTER);

        storeBtn = createStyledButton("STORE");
        storeBtn.setOnAction(e -> openStore());
        storeBtn.setDisable(true);

        heroesBtn = createStyledButton("HEROES");
        heroesBtn.setOnAction(e -> showHeroesList());
        heroesBtn.setDisable(true);

        settingsBtn = createStyledButton("SETTINGS");
        settingsBtn.setOnAction(e -> openSettings());
        settingsBtn.setDisable(true);

        menuButtons.getChildren().addAll(storeBtn, heroesBtn, settingsBtn);
        contentCard.getChildren().add(menuButtons);

        // Выбранный герой
        selectedHeroLabel = new Label("No hero selected");
        try {
            selectedHeroLabel.setFont(Font.font("Archangelsk", 12));
        } catch(Exception e) {
            selectedHeroLabel.setFont(Font.font("Verdana", 12));
        }
        selectedHeroLabel.setTextFill(Color.LIGHTBLUE);
        contentCard.getChildren().add(selectedHeroLabel);

        // Кнопка PLAY
        playBtn = createStyledButton("PLAY");
        playBtn.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: #1a1a2e; -fx-font-weight: bold; -fx-font-size: 16px; -fx-background-radius: 20; -fx-padding: 12 40;");
        playBtn.setOnAction(e -> startGame());
        playBtn.setDisable(true);
        contentCard.getChildren().add(playBtn);

        // Собираем всё вместе
        root.getChildren().add(topPanel);
        if (logoView != null) {
            root.getChildren().add(logoView);
        }
        root.getChildren().add(contentCard);

        // Добавляем отступ между элементами
        VBox.setMargin(topPanel, new javafx.geometry.Insets(0, 0, 10, 0));
        if (logoView != null) {
            VBox.setMargin(logoView, new javafx.geometry.Insets(20, 0, 20, 0));
        }

        Scene scene = new Scene(root, 1000, 800);
        primaryStage.setScene(scene);
    }

    private Button createStyledButton(String text) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: #a8d8ea; -fx-text-fill: #1a1a2e; -fx-font-weight: bold; -fx-font-size: 13px; -fx-background-radius: 15; -fx-padding: 8 20; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 0, 0);");
        try {
            btn.setFont(Font.font("Archangelsk", 13));
        } catch(Exception e) {
            btn.setFont(Font.font("Verdana", 13));
        }
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #c0e0f0; -fx-text-fill: #1a1a2e; -fx-font-weight: bold; -fx-font-size: 13px; -fx-background-radius: 15; -fx-padding: 8 20; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 8, 0, 0, 0);"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #a8d8ea; -fx-text-fill: #1a1a2e; -fx-font-weight: bold; -fx-font-size: 13px; -fx-background-radius: 15; -fx-padding: 8 20; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 0, 0);"));
        return btn;
    }

    private void login() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Error", "Please enter username and password!");
            return;
        }

        if (username.equals("admin") && password.equals("123")) {
            loggedInUser = username;
            loginStatus.setText("Logged in as: " + loggedInUser);
            loginStatus.setFill(Color.LIGHTGREEN);
            loginBtn.setDisable(true);
            logoutBtn.setDisable(false);
            usernameField.setDisable(true);
            passwordField.setDisable(true);

            storeBtn.setDisable(false);
            heroesBtn.setDisable(false);
            settingsBtn.setDisable(false);
            playBtn.setDisable(false);

            showAlert("Success", "Welcome " + loggedInUser + "!");
        } else {
            showAlert("Error", "Invalid username or password! Use admin/123");
        }
    }

    private void logout() {
        loggedInUser = null;
        loginStatus.setText("Not logged in");
        loginStatus.setFill(Color.LIGHTGRAY);
        loginBtn.setDisable(false);
        logoutBtn.setDisable(true);
        usernameField.setDisable(false);
        usernameField.clear();
        passwordField.setDisable(false);
        passwordField.clear();

        storeBtn.setDisable(true);
        heroesBtn.setDisable(true);
        settingsBtn.setDisable(true);
        playBtn.setDisable(true);
        selectedHero = null;
        selectedHeroLabel.setText("No hero selected");
    }

    private void showHeroesList() {
        if (heroesViewStage != null && heroesViewStage.isShowing()) {
            heroesViewStage.close();
        }

        heroesViewStage = new Stage();
        heroesViewStage.setTitle("Heroes");

        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #0a0a2a, #1a1a4a); -fx-padding: 20; -fx-background-radius: 15;");

        Text title = new Text("HEROES");
        try {
            title.setFont(Font.font("Archangelsk", 24));
        } catch(Exception e) {
            title.setFont(Font.font("Verdana", 24));
        }
        title.setFill(Color.GOLD);

        HBox heroesBox = new HBox(15);
        heroesBox.setAlignment(Pos.CENTER);

        Hero[] heroes = {new Aang(), new Katara(), new Zuko(), new Toph(), new Sokka()};
        for (Hero hero : heroes) {
            VBox card = createHeroViewCard(hero);
            heroesBox.getChildren().add(card);
        }

        Button closeBtn = createStyledButton("CLOSE");
        closeBtn.setOnAction(e -> heroesViewStage.close());

        root.getChildren().addAll(title, heroesBox, closeBtn);

        Scene scene = new Scene(root, 850, 400);
        heroesViewStage.setScene(scene);
        heroesViewStage.show();
    }

    private VBox createHeroViewCard(Hero hero) {
        VBox card = new VBox(5);
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: rgba(255,255,255,0.15); -fx-background-radius: 15; -fx-padding: 15; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 8, 0, 0, 0);");
        card.setPrefWidth(140);
        card.setPrefHeight(200);

        ImageView heroImage = loadHeroImage(hero.getName().toLowerCase());
        if (heroImage != null) {
            heroImage.setFitWidth(80);
            heroImage.setFitHeight(80);
            card.getChildren().add(heroImage);
        } else {
            Text placeholder = new Text(hero.getName().substring(0, 1));
            placeholder.setFont(Font.font("Verdana", 40));
            placeholder.setFill(Color.GRAY);
            card.getChildren().add(placeholder);
        }

        Text name = new Text(hero.getName());
        try {
            name.setFont(Font.font("Archangelsk", 14));
        } catch(Exception e) {
            name.setFont(Font.font("Verdana", 14));
        }
        name.setFill(Color.WHITE);
        name.setStyle("-fx-font-weight: bold;");

        Text role = new Text(hero.getRole());
        try {
            role.setFont(Font.font("Archangelsk", 11));
        } catch(Exception e) {
            role.setFont(Font.font("Verdana", 11));
        }
        role.setFill(Color.LIGHTGRAY);

        Text element = new Text(hero.getElement());
        try {
            element.setFont(Font.font("Archangelsk", 10));
        } catch(Exception e) {
            element.setFont(Font.font("Verdana", 10));
        }
        element.setFill(Color.LIGHTGRAY);

        card.getChildren().addAll(name, role, element);
        return card;
    }

    private void openStore() {
        Stage storeStage = new Stage();
        storeStage.setTitle("Store");

        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #0a0a2a, #1a1a4a); -fx-padding: 25; -fx-background-radius: 15;");

        Text title = new Text("STORE");
        try {
            title.setFont(Font.font("Archangelsk", 28));
        } catch(Exception e) {
            title.setFont(Font.font("Verdana", 28));
        }
        title.setFill(Color.GOLD);

        Button manaPotionBtn = createStoreButton("MANA POTION", "Restores 40 MP", 20);
        manaPotionBtn.setOnAction(e -> {
            if (selectedHero != null && selectedHero.getGold() >= 20) {
                selectedHero.addGold(-20);
                selectedHero.restoreMana(40);
                showAlert("Store", "Mana Potion purchased! +40 MP");
                storeStage.close();
            } else if (selectedHero == null) {
                showAlert("Store", "Select a hero first!");
            } else {
                showAlert("Store", "Not enough gold!");
            }
        });

        Button levelPotionBtn = createStoreButton("LEVEL POTION", "Increases level by 1", 50);
        levelPotionBtn.setOnAction(e -> {
            if (selectedHero != null && selectedHero.getGold() >= 50) {
                selectedHero.addGold(-50);
                selectedHero.addExperience(100);
                showAlert("Store", "Level Potion purchased! Level up!");
                storeStage.close();
            } else if (selectedHero == null) {
                showAlert("Store", "Select a hero first!");
            } else {
                showAlert("Store", "Not enough gold!");
            }
        });

        Button helmetBtn = createStoreButton("HELMET", "Reduces incoming damage by 20%", 50);
        helmetBtn.setOnAction(e -> {
            if (selectedHero != null && selectedHero.getGold() >= 50 && !selectedHero.hasHelmet()) {
                selectedHero.addGold(-50);
                selectedHero.buyHelmet();
                showAlert("Store", "Helmet purchased! Damage reduced by 20%");
                storeStage.close();
            } else if (selectedHero == null) {
                showAlert("Store", "Select a hero first!");
            } else if (selectedHero.hasHelmet()) {
                showAlert("Store", "You already have a helmet!");
            } else {
                showAlert("Store", "Not enough gold!");
            }
        });

        Button closeBtn = createStyledButton("CLOSE");
        closeBtn.setOnAction(e -> storeStage.close());

        root.getChildren().addAll(title, manaPotionBtn, levelPotionBtn, helmetBtn, closeBtn);

        Scene scene = new Scene(root, 400, 450);
        storeStage.setScene(scene);
        storeStage.show();
    }

    private Button createStoreButton(String name, String description, int price) {
        VBox btnContent = new VBox(3);
        btnContent.setAlignment(Pos.CENTER);

        Text nameText = new Text(name);
        try {
            nameText.setFont(Font.font("Archangelsk", 14));
        } catch(Exception e) {
            nameText.setFont(Font.font("Verdana", 14));
        }
        nameText.setFill(Color.WHITE);

        Text descText = new Text(description);
        try {
            descText.setFont(Font.font("Archangelsk", 10));
        } catch(Exception e) {
            descText.setFont(Font.font("Verdana", 10));
        }
        descText.setFill(Color.LIGHTGRAY);

        Text priceText = new Text(price + " gold");
        try {
            priceText.setFont(Font.font("Archangelsk", 12));
        } catch(Exception e) {
            priceText.setFont(Font.font("Verdana", 12));
        }
        priceText.setFill(Color.GOLD);

        btnContent.getChildren().addAll(nameText, descText, priceText);

        Button btn = new Button();
        btn.setGraphic(btnContent);
        btn.setStyle("-fx-background-color: #a8d8ea; -fx-background-radius: 15; -fx-padding: 10 20; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 8, 0, 0, 0);");
        btn.setPrefWidth(250);

        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #c0e0f0; -fx-background-radius: 15; -fx-padding: 10 20; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 0);"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #a8d8ea; -fx-background-radius: 15; -fx-padding: 10 20; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 8, 0, 0, 0);"));

        return btn;
    }

    private void openSettings() {
        Stage settingsStage = new Stage();
        settingsStage.setTitle("Settings");

        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #0a0a2a, #1a1a4a); -fx-padding: 20; -fx-background-radius: 15;");

        Text title = new Text("SETTINGS");
        try {
            title.setFont(Font.font("Archangelsk", 24));
        } catch(Exception e) {
            title.setFont(Font.font("Verdana", 24));
        }
        title.setFill(Color.GOLD);

        CheckBox musicCheck = new CheckBox("Enable Music");
        musicCheck.setStyle("-fx-text-fill: white;");
        try {
            musicCheck.setFont(Font.font("Archangelsk", 12));
        } catch(Exception e) {
            musicCheck.setFont(Font.font("Verdana", 12));
        }
        musicCheck.setSelected(true);

        CheckBox soundCheck = new CheckBox("Enable Sound Effects");
        soundCheck.setStyle("-fx-text-fill: white;");
        try {
            soundCheck.setFont(Font.font("Archangelsk", 12));
        } catch(Exception e) {
            soundCheck.setFont(Font.font("Verdana", 12));
        }
        soundCheck.setSelected(true);

        Button saveBtn = createStyledButton("SAVE");
        saveBtn.setOnAction(e -> {
            showAlert("Settings", "Settings saved!");
            settingsStage.close();
        });

        root.getChildren().addAll(title, musicCheck, soundCheck, saveBtn);

        Scene scene = new Scene(root, 350, 250);
        settingsStage.setScene(scene);
        settingsStage.show();
    }

    private void startGame() {
        if (loggedInUser == null) {
            showAlert("Error", "Please login first!");
            return;
        }

        Stage selectHeroStage = new Stage();
        selectHeroStage.setTitle("Select Your Hero");

        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #0a0a2a, #1a1a4a); -fx-padding: 20; -fx-background-radius: 15;");

        Text title = new Text("SELECT YOUR HERO");
        try {
            title.setFont(Font.font("Archangelsk", 24));
        } catch(Exception e) {
            title.setFont(Font.font("Verdana", 24));
        }
        title.setFill(Color.GOLD);

        HBox heroesBox = new HBox(15);
        heroesBox.setAlignment(Pos.CENTER);

        Hero[] heroes = {new Aang(), new Katara(), new Zuko(), new Toph(), new Sokka()};
        for (Hero hero : heroes) {
            VBox card = createHeroSelectCard(hero, selectHeroStage);
            heroesBox.getChildren().add(card);
        }

        root.getChildren().addAll(title, heroesBox);

        Scene scene = new Scene(root, 850, 350);
        selectHeroStage.setScene(scene);
        selectHeroStage.show();
    }

    private VBox createHeroSelectCard(Hero hero, Stage stageToClose) {
        VBox card = new VBox(5);
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: rgba(255,255,255,0.15); -fx-background-radius: 15; -fx-padding: 15; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 8, 0, 0, 0);");
        card.setPrefWidth(140);
        card.setPrefHeight(200);

        ImageView heroImage = loadHeroImage(hero.getName().toLowerCase());
        if (heroImage != null) {
            heroImage.setFitWidth(80);
            heroImage.setFitHeight(80);
            card.getChildren().add(heroImage);
        } else {
            Text placeholder = new Text(hero.getName().substring(0, 1));
            placeholder.setFont(Font.font("Verdana", 40));
            placeholder.setFill(Color.GRAY);
            card.getChildren().add(placeholder);
        }

        Text name = new Text(hero.getName());
        try {
            name.setFont(Font.font("Archangelsk", 14));
        } catch(Exception e) {
            name.setFont(Font.font("Verdana", 14));
        }
        name.setFill(Color.WHITE);
        name.setStyle("-fx-font-weight: bold;");

        Text role = new Text(hero.getRole());
        try {
            role.setFont(Font.font("Archangelsk", 11));
        } catch(Exception e) {
            role.setFont(Font.font("Verdana", 11));
        }
        role.setFill(Color.LIGHTGRAY);

        Text element = new Text(hero.getElement());
        try {
            element.setFont(Font.font("Archangelsk", 10));
        } catch(Exception e) {
            element.setFont(Font.font("Verdana", 10));
        }
        element.setFill(Color.LIGHTGRAY);

        card.getChildren().addAll(name, role, element);

        card.setOnMouseClicked(e -> {
            selectedHero = hero;
            selectedHeroLabel.setText("Selected: " + hero.getName() + " (" + hero.getRole() + ")");
            selectedHeroLabel.setTextFill(Color.LIGHTGREEN);
            stageToClose.close();
            startGameWithHero();
        });

        card.setOnMouseEntered(ev -> card.setStyle("-fx-background-color: rgba(255,255,255,0.3); -fx-background-radius: 15; -fx-padding: 15; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 0);"));
        card.setOnMouseExited(ev -> card.setStyle("-fx-background-color: rgba(255,255,255,0.15); -fx-background-radius: 15; -fx-padding: 15; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 8, 0, 0, 0);"));

        return card;
    }

    private void startGameWithHero() {
        if (selectedHero == null) {
            showAlert("Error", "Please select a hero!");
            return;
        }

        primaryStage.close();

        // Вместо GameScreen используем GameMap
        GameMap gameMap = new GameMap(selectedHero, loggedInUser);
        Stage gameStage = new Stage();
        gameMap.start(gameStage);
    }

    private Image loadImage(String fileName) {
        try {
            File file = new File("images/" + fileName);
            if (file.exists()) {
                return new Image(file.toURI().toString());
            } else {
                System.out.println("Image not found: " + file.getAbsolutePath());
            }
        } catch (Exception e) {
            System.out.println("Error loading image: " + e.getMessage());
        }
        return null;
    }

    private ImageView loadHeroImage(String heroName) {
        try {
            String[] possibleNames = {heroName, heroName.toLowerCase()};
            for (String name : possibleNames) {
                File file = new File("images/" + name + ".png");
                if (file.exists()) {
                    Image img = new Image(file.toURI().toString());
                    return new ImageView(img);
                }
            }
        } catch (Exception e) {}
        return null;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}