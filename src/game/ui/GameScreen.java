//package game.ui;
//
//import javafx.geometry.Pos;
//import javafx.scene.Scene;
//import javafx.scene.control.*;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.layout.*;
//import javafx.scene.paint.Color;
//import javafx.scene.text.Font;
//import javafx.scene.text.Text;
//import javafx.stage.Stage;
//import game.heroes.*;
//import game.enemies.*;
//import java.io.File;
//import java.util.ArrayList;
//import java.util.List;
//
//public class GameScreen {
//
//    private Hero playerHero;
//    private List<Hero> team;
//    private List<Enemy> enemies;
//    private VBox battleLog;
//    private VBox heroesContainer;
//    private VBox enemiesContainer;
//    private Stage stage;
//    private StackPane root;
//    private StackPane displayStack;
//
//    public GameScreen(Hero selectedHero, String username) {
//        this.playerHero = selectedHero;
//        this.team = new ArrayList<>();
//        this.enemies = new ArrayList<>();
//
//        // Создаём команду из 5 героев, но игрок управляет только выбранным
//        team.add(selectedHero);
//        if (!selectedHero.getName().equals("Aang")) team.add(new Aang());
//        if (!selectedHero.getName().equals("Katara")) team.add(new Katara());
//        if (!selectedHero.getName().equals("Zuko")) team.add(new Zuko());
//        if (!selectedHero.getName().equals("Toph")) team.add(new Toph());
//        if (!selectedHero.getName().equals("Sokka")) team.add(new Sokka());
//    }
//
//    public void start(Stage stage) {
//        this.stage = stage;
//        stage.setTitle("Avatar Arena - Game");
//        stage.setResizable(false);
//
//        // Враги
//        enemies.add(new FireSoldier());
//        enemies.add(new FireCommander());
//        enemies.add(new FireLord());
//
//        root = new StackPane();
//
//        Image backgroundImage = loadImage("gamefon.png");
//        if (backgroundImage != null) {
//            ImageView backgroundView = new ImageView(backgroundImage);
//            backgroundView.setFitWidth(1000);
//            backgroundView.setFitHeight(800);
//            backgroundView.setPreserveRatio(false);
//            root.getChildren().add(backgroundView);
//        } else {
//            root.setStyle("-fx-background-color: linear-gradient(to bottom, #0a0a2a, #1a1a4a);");
//        }
//
//        VBox contentBox = new VBox(10);
//        contentBox.setStyle("-fx-background-color: rgba(0,0,0,0.6); -fx-padding: 20; -fx-background-radius: 15;");
//        contentBox.setMaxWidth(900);
//
//        Text title = new Text("FIGHT - Your Hero: " + playerHero.getName());
//        try {
//            title.setFont(Font.font("Archangelsk", 20));
//        } catch(Exception e) {
//            title.setFont(Font.font("Verdana", 20));
//        }
//        title.setFill(Color.GOLD);
//
//        HBox toggleButtons = new HBox(15);
//        toggleButtons.setAlignment(Pos.CENTER);
//
//        Button heroesToggleBtn = createGameButton("HEROES");
//        heroesToggleBtn.setOnAction(e -> showHeroes());
//
//        Button enemiesToggleBtn = createGameButton("ENEMIES");
//        enemiesToggleBtn.setOnAction(e -> showEnemies());
//
//        toggleButtons.getChildren().addAll(heroesToggleBtn, enemiesToggleBtn);
//
//        heroesContainer = new VBox(8);
//        refreshHeroesUI();
//        ScrollPane heroesScroll = new ScrollPane(heroesContainer);
//        heroesScroll.setFitToWidth(true);
//        heroesScroll.setPrefHeight(350);
//        heroesScroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
//
//        enemiesContainer = new VBox(8);
//        refreshEnemiesUI();
//        ScrollPane enemiesScroll = new ScrollPane(enemiesContainer);
//        enemiesScroll.setFitToWidth(true);
//        enemiesScroll.setPrefHeight(350);
//        enemiesScroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
//
//        displayStack = new StackPane();
//        displayStack.getChildren().addAll(heroesScroll, enemiesScroll);
//        heroesScroll.setVisible(true);
//        enemiesScroll.setVisible(false);
//
//        Text logTitle = new Text("BATTLE LOG");
//        try {
//            logTitle.setFont(Font.font("Archangelsk", 14));
//        } catch(Exception e) {
//            logTitle.setFont(Font.font("Verdana", 14));
//        }
//        logTitle.setFill(Color.LIGHTBLUE);
//
//        battleLog = new VBox(5);
//        battleLog.setStyle("-fx-background-color: rgba(0,0,0,0.5); -fx-padding: 10; -fx-background-radius: 10;");
//
//        ScrollPane logScroll = new ScrollPane(battleLog);
//        logScroll.setFitToWidth(true);
//        logScroll.setPrefHeight(120);
//        logScroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
//
//        Button backButton = createGameButton("BACK TO MENU");
//        backButton.setOnAction(e -> backToMenu());
//
//        contentBox.getChildren().addAll(title, toggleButtons, displayStack, logTitle, logScroll, backButton);
//        root.getChildren().add(contentBox);
//
//        Scene scene = new Scene(root, 850, 750);
//        stage.setScene(scene);
//        stage.show();
//    }
//
//    private Button createGameButton(String text) {
//        Button btn = new Button(text);
//        btn.setStyle("-fx-background-color: #a8d8ea; -fx-text-fill: #1a1a2e; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 15; -fx-padding: 8 20; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 8, 0, 0, 0);");
//        try {
//            btn.setFont(Font.font("Archangelsk", 14));
//        } catch(Exception e) {
//            btn.setFont(Font.font("Verdana", 14));
//        }
//        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #c0e0f0; -fx-text-fill: #1a1a2e; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 15; -fx-padding: 8 20; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 0);"));
//        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #a8d8ea; -fx-text-fill: #1a1a2e; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 15; -fx-padding: 8 20; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 8, 0, 0, 0);"));
//        return btn;
//    }
//
//    private void showHeroes() {
//        for (javafx.scene.Node node : displayStack.getChildren()) {
//            if (node instanceof ScrollPane) {
//                ScrollPane sp = (ScrollPane) node;
//                sp.setVisible(sp.getContent() == heroesContainer);
//            }
//        }
//    }
//
//    private void showEnemies() {
//        for (javafx.scene.Node node : displayStack.getChildren()) {
//            if (node instanceof ScrollPane) {
//                ScrollPane sp = (ScrollPane) node;
//                sp.setVisible(sp.getContent() == enemiesContainer);
//            }
//        }
//    }
//
//    private Image loadImage(String fileName) {
//        try {
//            File file = new File("images/" + fileName);
//            if (file.exists()) {
//                return new Image(file.toURI().toString());
//            }
//        } catch (Exception e) {}
//        return null;
//    }
//
//    private ImageView loadHeroImage(String heroName) {
//        try {
//            String[] possibleNames = {heroName, heroName.toLowerCase()};
//            for (String name : possibleNames) {
//                File file = new File("images/" + name + ".png");
//                if (file.exists()) {
//                    Image img = new Image(file.toURI().toString());
//                    ImageView view = new ImageView(img);
//                    view.setFitWidth(50);
//                    view.setFitHeight(50);
//                    return view;
//                }
//            }
//        } catch (Exception e) {}
//        return null;
//    }
//
//    private ImageView loadEnemyImage(String enemyName) {
//        try {
//            String fileName = enemyName.toLowerCase().replace(" ", "");
//            File file = new File("images/" + fileName + ".png");
//            if (file.exists()) {
//                Image img = new Image(file.toURI().toString());
//                ImageView view = new ImageView(img);
//                view.setFitWidth(50);
//                view.setFitHeight(50);
//                return view;
//            }
//        } catch (Exception e) {}
//        return null;
//    }
//
//    private void refreshEnemiesUI() {
//        enemiesContainer.getChildren().clear();
//        for (Enemy enemy : enemies) {
//            enemiesContainer.getChildren().add(createEnemyCard(enemy));
//        }
//    }
//
//    private HBox createHeroCard(Hero hero) {
//        HBox card = new HBox(15);
//        card.setStyle("-fx-background-color: rgba(255,255,255,0.15); -fx-background-radius: 15; -fx-padding: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 8, 0, 0, 0);");
//        card.setPrefWidth(700);
//
//        ImageView heroImage = loadHeroImage(hero.getName().toLowerCase());
//        if (heroImage != null) {
//            card.getChildren().add(heroImage);
//        } else {
//            Text placeholder = new Text(hero.getName().substring(0, 1));
//            placeholder.setFont(Font.font("Verdana", 30));
//            placeholder.setFill(Color.GRAY);
//            card.getChildren().add(placeholder);
//        }
//
//        VBox infoBox = new VBox(4);
//
//        String playerMark = (hero == playerHero) ? "YOU - " : "";
//        String helmetIcon = hero.hasHelmet() ? "SHIELD " : "";
//        Text nameText = new Text(playerMark + helmetIcon + hero.getName() + " (" + hero.getRole() + ")");
//        try {
//            nameText.setFont(Font.font("Archangelsk", 13));
//        } catch(Exception e) {
//            nameText.setFont(Font.font("Verdana", 13));
//        }
//        nameText.setFill((hero == playerHero) ? Color.GREENYELLOW : (hero.hasHelmet() ? Color.LAVENDER : Color.WHITE));
//
//        Text elementText = new Text("Element: " + hero.getElement());
//        try {
//            elementText.setFont(Font.font("Archangelsk", 11));
//        } catch(Exception e) {
//            elementText.setFont(Font.font("Verdana", 11));
//        }
//        elementText.setFill(Color.LIGHTGRAY);
//
//        Text levelText = new Text("Level: " + hero.getLevel());
//        try {
//            levelText.setFont(Font.font("Archangelsk", 11));
//        } catch(Exception e) {
//            levelText.setFont(Font.font("Verdana", 11));
//        }
//        levelText.setFill(Color.LIGHTGRAY);
//
//        ProgressBar hpBar = new ProgressBar((double) hero.getHealth() / hero.getMaxHealth());
//        hpBar.setStyle("-fx-accent: #2ecc71; -fx-background-color: #e74c3c; -fx-background-radius: 10;");
//        hpBar.setPrefWidth(200);
//        hpBar.setPrefHeight(8);
//
//        Text hpValue = new Text(hero.getHealth() + "/" + hero.getMaxHealth());
//        hpValue.setFont(Font.font("Verdana", 10));
//        hpValue.setFill(Color.LIGHTGREEN);
//
//        HBox hpRow = new HBox(5);
//        Label hpLabel = new Label("HP");
//        hpLabel.setFont(Font.font("Verdana", 10));
//        hpLabel.setTextFill(Color.LIGHTGREEN);
//        hpRow.getChildren().addAll(hpLabel, hpBar, hpValue);
//
//        Text damageText = new Text("Damage: " + hero.calculateDamage());
//        try {
//            damageText.setFont(Font.font("Archangelsk", 11));
//        } catch(Exception e) {
//            damageText.setFont(Font.font("Verdana", 11));
//        }
//        damageText.setFill(Color.LIGHTCORAL);
//
//        infoBox.getChildren().addAll(nameText, elementText, levelText, hpRow, damageText);
//        card.getChildren().add(infoBox);
//
//        return card;
//    }
//
//    private HBox createEnemyCard(Enemy enemy) {
//        HBox card = new HBox(15);
//        card.setStyle("-fx-background-color: rgba(255,100,100,0.2); -fx-background-radius: 15; -fx-padding: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 8, 0, 0, 0);");
//        card.setPrefWidth(700);
//
//        ImageView enemyImage = loadEnemyImage(enemy.getName());
//        if (enemyImage != null) {
//            card.getChildren().add(enemyImage);
//        } else {
//            Text placeholder = new Text(enemy.getName().substring(0, 1));
//            placeholder.setFont(Font.font("Verdana", 30));
//            placeholder.setFill(Color.RED);
//            card.getChildren().add(placeholder);
//        }
//
//        VBox infoBox = new VBox(4);
//
//        Text nameText = new Text(enemy.getName());
//        try {
//            nameText.setFont(Font.font("Archangelsk", 13));
//        } catch(Exception e) {
//            nameText.setFont(Font.font("Verdana", 13));
//        }
//        nameText.setFill(Color.LIGHTCORAL);
//
//        Text elementText = new Text("Element: " + enemy.getElement());
//        try {
//            elementText.setFont(Font.font("Archangelsk", 11));
//        } catch(Exception e) {
//            elementText.setFont(Font.font("Verdana", 11));
//        }
//        elementText.setFill(Color.RED);
//
//        ProgressBar hpBar = new ProgressBar((double) enemy.getHealth() / enemy.getMaxHealth());
//        hpBar.setStyle("-fx-accent: #dc143c; -fx-background-color: #4a0000; -fx-background-radius: 10;");
//        hpBar.setPrefWidth(200);
//        hpBar.setPrefHeight(8);
//
//        Text hpValue = new Text(enemy.getHealth() + "/" + enemy.getMaxHealth());
//        hpValue.setFont(Font.font("Verdana", 10));
//        hpValue.setFill(Color.LIGHTCORAL);
//
//        HBox hpRow = new HBox(5);
//        Label hpLabel = new Label("HP");
//        hpLabel.setFont(Font.font("Verdana", 10));
//        hpLabel.setTextFill(Color.LIGHTCORAL);
//        hpRow.getChildren().addAll(hpLabel, hpBar, hpValue);
//
//        Text damageText = new Text("Damage: " + enemy.calculateDamage());
//        try {
//            damageText.setFont(Font.font("Archangelsk", 11));
//        } catch(Exception e) {
//            damageText.setFont(Font.font("Verdana", 11));
//        }
//        damageText.setFill(Color.LIGHTCORAL);
//
//        Text rewardText = new Text("Reward: " + enemy.getGoldReward() + " gold / " + enemy.getExperienceReward() + " exp");
//        try {
//            rewardText.setFont(Font.font("Archangelsk", 10));
//        } catch(Exception e) {
//            rewardText.setFont(Font.font("Verdana", 10));
//        }
//        rewardText.setFill(Color.GOLD);
//
//        Button attackButton = createGameButton("ATTACK");
//        attackButton.setOnAction(e -> attack(enemy, attackButton, hpBar, hpValue, card));
//
//        infoBox.getChildren().addAll(nameText, elementText, hpRow, damageText, rewardText);
//        card.getChildren().addAll(infoBox, attackButton);
//
//        return card;
//    }
//
//    private void attack(Enemy enemy, Button attackButton, ProgressBar hpBar, Text hpValue, HBox card) {
//        if (!playerHero.isAlive()) {
//            addToBattleLog("You are defeated! Cannot attack!", Color.RED);
//            return;
//        }
//
//        if (enemy.isAlive()) {
//            int damage = playerHero.calculateDamage();
//            enemy.takeDamage(damage);
//
//            addToBattleLog(playerHero.getName() + " deals " + damage + " damage to " + enemy.getName(), Color.LIGHTBLUE);
//
//            hpBar.setProgress((double) enemy.getHealth() / enemy.getMaxHealth());
//            hpValue.setText(enemy.getHealth() + "/" + enemy.getMaxHealth());
//
//            if (!enemy.isAlive()) {
//                attackButton.setDisable(true);
//                attackButton.setText("DEFEATED");
//                attackButton.setStyle("-fx-background-color: #555; -fx-text-fill: gray;");
//                card.setStyle("-fx-background-color: rgba(100,100,100,0.3); -fx-background-radius: 15; -fx-padding: 10;");
//
//                playerHero.addGold(enemy.getGoldReward());
//                playerHero.addExperience(enemy.getExperienceReward());
//
//                addToBattleLog(playerHero.getName() + " defeated " + enemy.getName() + " +" + enemy.getGoldReward() + " gold +" + enemy.getExperienceReward() + " exp", Color.GREENYELLOW);
//
//                refreshHeroesUI();
//            } else {
//                int enemyDamage = enemy.calculateDamage();
//                playerHero.takeDamage(enemyDamage);
//                addToBattleLog(enemy.getName() + " counterattacks for " + enemyDamage + " damage to " + playerHero.getName(), Color.ORANGE);
//
//                if (!playerHero.isAlive()) {
//                    addToBattleLog(playerHero.getName() + " has been defeated!", Color.RED);
//                }
//
//                refreshHeroesUI();
//            }
//        }
//    }
//
//    private void refreshHeroesUI() {
//        heroesContainer.getChildren().clear();
//        for (Hero hero : team) {
//            heroesContainer.getChildren().add(createHeroCard(hero));
//        }
//    }
//
//    private void addToBattleLog(String message, Color color) {
//        Label logEntry = new Label(message);
//        try {
//            logEntry.setFont(Font.font("Archangelsk", 11));
//        } catch(Exception e) {
//            logEntry.setFont(Font.font("Verdana", 11));
//        }
//        logEntry.setTextFill(color);
//        battleLog.getChildren().add(0, logEntry);
//
//        while (battleLog.getChildren().size() > 15) {
//            battleLog.getChildren().remove(battleLog.getChildren().size() - 1);
//        }
//    }
//
//    private void backToMenu() {
//        stage.close();
//        GameMenu menu = new GameMenu();
//        Stage menuStage = new Stage();
//        menu.start(menuStage);
//    }
//}