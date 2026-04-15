package game.ui;

import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import game.heroes.Hero;
import game.enemies.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameMap {

    private Hero playerHero;
    private String username;
    private Stage stage;

    // Карта
    private static final int SIZE = 8; // 8x8 клеток
    private static final int CELL_SIZE = 70; // пикселей на клетку

    private GridPane mapGrid;
    private ImageView heroImageView;
    private int heroX = 4, heroY = 4; // позиция героя (центр)

    private List<Enemy> enemies;
    private List<ImageView> enemyViews;
    private List<int[]> enemyPositions;

    private VBox battleLog;
    private Random random = new Random();

    private boolean isPlayerTurn = true;

    public GameMap(Hero selectedHero, String username) {
        this.playerHero = selectedHero;
        this.username = username;
        this.enemies = new ArrayList<>();
        this.enemyViews = new ArrayList<>();
        this.enemyPositions = new ArrayList<>();
    }

    public void start(Stage stage) {
        this.stage = stage;
        stage.setTitle("Avatar Arena - " + playerHero.getName());
        stage.setResizable(false);

        // Корневой контейнер
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #0a0a2a;");

        // Верхняя панель с информацией
        HBox topPanel = createTopPanel();
        root.setTop(topPanel);

        // Карта
        mapGrid = new GridPane();
        mapGrid.setAlignment(Pos.CENTER);
        mapGrid.setGridLinesVisible(true);
        mapGrid.setStyle("-fx-background-color: #2a2a4a;");
        createMap();

        root.setCenter(mapGrid);

        // Правая панель с кнопками и логом
        VBox rightPanel = createRightPanel();
        root.setRight(rightPanel);

        // Создаём врагов
        createEnemies();

        Scene scene = new Scene(root, 950, 650);
        stage.setScene(scene);
        stage.show();

        // Запускаем AI врагов
        startEnemyAI();
    }

    private HBox createTopPanel() {
        HBox panel = new HBox(20);
        panel.setAlignment(Pos.CENTER);
        panel.setStyle("-fx-background-color: rgba(0,0,0,0.7); -fx-padding: 10;");

        Text nameText = new Text("Hero: " + playerHero.getName() + " (" + playerHero.getRole() + ")");
        nameText.setFont(Font.font("Verdana", 14));
        nameText.setFill(Color.GOLD);

        Text levelText = new Text("Level: " + playerHero.getLevel());
        levelText.setFont(Font.font("Verdana", 14));
        levelText.setFill(Color.LIGHTGREEN);

        Text hpText = new Text("HP: " + playerHero.getHealth() + "/" + playerHero.getMaxHealth());
        hpText.setFont(Font.font("Verdana", 14));
        hpText.setFill(Color.LIGHTGREEN);
        hpText.setId("hpText");

        Text mpText = new Text("MP: " + playerHero.getMana() + "/" + playerHero.getMaxMana());
        mpText.setFont(Font.font("Verdana", 14));
        mpText.setFill(Color.LIGHTBLUE);
        mpText.setId("mpText");

        Text goldText = new Text("Gold: " + playerHero.getGold());
        goldText.setFont(Font.font("Verdana", 14));
        goldText.setFill(Color.GOLD);
        goldText.setId("goldText");

        panel.getChildren().addAll(nameText, levelText, hpText, mpText, goldText);
        return panel;
    }

    private VBox createRightPanel() {
        VBox panel = new VBox(15);
        panel.setAlignment(Pos.CENTER);
        panel.setStyle("-fx-background-color: rgba(0,0,0,0.7); -fx-padding: 15;");
        panel.setPrefWidth(200);

        // Кнопка атаки
        Button attackBtn = new Button("⚔ ATTACK");
        attackBtn.setStyle("-fx-background-color: #dc143c; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 15; -fx-padding: 10;");
        attackBtn.setPrefWidth(150);
        attackBtn.setOnAction(e -> attackNearestEnemy());

        // Кнопка возврата в меню
        Button backBtn = new Button("BACK TO MENU");
        backBtn.setStyle("-fx-background-color: #f39c12; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 15; -fx-padding: 10;");
        backBtn.setPrefWidth(150);
        backBtn.setOnAction(e -> backToMenu());

        // Лог боя
        Text logTitle = new Text("BATTLE LOG");
        logTitle.setFont(Font.font("Verdana", 14));
        logTitle.setFill(Color.LIGHTBLUE);

        battleLog = new VBox(5);
        battleLog.setStyle("-fx-background-color: rgba(0,0,0,0.5); -fx-padding: 10; -fx-background-radius: 10;");
        battleLog.setPrefHeight(300);

        ScrollPane logScroll = new ScrollPane(battleLog);
        logScroll.setFitToWidth(true);
        logScroll.setPrefHeight(300);
        logScroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        panel.getChildren().addAll(attackBtn, backBtn, logTitle, logScroll);
        return panel;
    }

    private void createMap() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                StackPane cell = new StackPane();
                cell.setPrefSize(CELL_SIZE, CELL_SIZE);
                cell.setStyle("-fx-background-color: rgba(50,50,80,0.8); -fx-border-color: #444; -fx-border-width: 1;");

                final int x = i;
                final int y = j;
                cell.setOnMouseClicked(e -> moveHero(x, y));

                mapGrid.add(cell, j, i);
            }
        }

        // Добавляем героя
        heroImageView = createHeroImage();
        StackPane heroCell = (StackPane) mapGrid.getChildren().get(heroY * SIZE + heroX);
        heroCell.getChildren().add(heroImageView);
    }

    private ImageView createHeroImage() {
        ImageView imageView = new ImageView();
        Image img = loadHeroImage(playerHero.getName().toLowerCase());
        if (img != null) {
            imageView.setImage(img);
            imageView.setFitWidth(50);
            imageView.setFitHeight(50);
        } else {
            imageView.setStyle("-fx-background-color: #FFD700; -fx-background-radius: 25;");
        }
        return imageView;
    }

    private void createEnemies() {
        // Создаём 3 врагов в случайных местах (не на позиции героя)
        for (int i = 0; i < 3; i++) {
            Enemy enemy;
            if (i == 0) enemy = new FireSoldier();
            else if (i == 1) enemy = new FireCommander();
            else enemy = new FireLord();

            enemies.add(enemy);

            int x, y;
            do {
                x = random.nextInt(SIZE);
                y = random.nextInt(SIZE);
            } while ((x == heroX && y == heroY) || isEnemyAt(x, y));

            enemyPositions.add(new int[]{x, y});

            // Добавляем изображение врага
            ImageView enemyView = createEnemyImage(enemy);
            enemyViews.add(enemyView);

            StackPane cell = (StackPane) mapGrid.getChildren().get(y * SIZE + x);
            cell.getChildren().add(enemyView);
        }
    }

    private ImageView createEnemyImage(Enemy enemy) {
        ImageView imageView = new ImageView();
        Image img = loadEnemyImage(enemy.getName());
        if (img != null) {
            imageView.setImage(img);
            imageView.setFitWidth(45);
            imageView.setFitHeight(45);
        } else {
            imageView.setStyle("-fx-background-color: #DC143C; -fx-background-radius: 25;");
        }
        return imageView;
    }

    private void moveHero(int targetX, int targetY) {
        if (!isPlayerTurn) return;
        if (Math.abs(targetX - heroX) + Math.abs(targetY - heroY) != 1) return;
        if (isEnemyAt(targetX, targetY)) return;

        // Обновляем позицию
        StackPane oldCell = (StackPane) mapGrid.getChildren().get(heroY * SIZE + heroX);
        oldCell.getChildren().remove(heroImageView);

        heroX = targetX;
        heroY = targetY;

        StackPane newCell = (StackPane) mapGrid.getChildren().get(heroY * SIZE + heroX);
        newCell.getChildren().add(heroImageView);

        // Проверяем, есть ли враг рядом (для атаки)
        checkNearbyEnemy();

        // Ход врагов
        enemyTurn();
    }

    private void enemyTurn() {
        isPlayerTurn = false;

        // Каждый враг двигается к герою
        for (int i = 0; i < enemies.size(); i++) {
            if (!enemies.get(i).isAlive()) continue;

            int[] pos = enemyPositions.get(i);
            int dx = Integer.compare(heroX - pos[0], 0);
            int dy = Integer.compare(heroY - pos[1], 0);

            int newX = pos[0];
            int newY = pos[1];

            // Двигаемся по горизонтали или вертикали
            if (dx != 0 && !isEnemyAt(pos[0] + dx, pos[1])) {
                newX = pos[0] + dx;
            } else if (dy != 0 && !isEnemyAt(pos[0], pos[1] + dy)) {
                newY = pos[1] + dy;
            }

            if (newX != pos[0] || newY != pos[1]) {
                // Перемещаем врага
                StackPane oldCell = (StackPane) mapGrid.getChildren().get(pos[1] * SIZE + pos[0]);
                oldCell.getChildren().remove(enemyViews.get(i));

                enemyPositions.set(i, new int[]{newX, newY});

                StackPane newCell = (StackPane) mapGrid.getChildren().get(newY * SIZE + newX);
                newCell.getChildren().add(enemyViews.get(i));
            }
        }

        // Проверяем, атакует ли враг героя
        for (int i = 0; i < enemies.size(); i++) {
            if (!enemies.get(i).isAlive()) continue;
            int[] pos = enemyPositions.get(i);
            if (Math.abs(pos[0] - heroX) + Math.abs(pos[1] - heroY) == 1) {
                enemyAttack(i);
            }
        }

        isPlayerTurn = true;
        updateUI();
    }

    private void attackNearestEnemy() {
        if (!isPlayerTurn) return;

        // Ищем ближайшего врага
        int nearestIndex = -1;
        int minDist = Integer.MAX_VALUE;

        for (int i = 0; i < enemies.size(); i++) {
            if (!enemies.get(i).isAlive()) continue;
            int[] pos = enemyPositions.get(i);
            int dist = Math.abs(pos[0] - heroX) + Math.abs(pos[1] - heroY);
            if (dist < minDist) {
                minDist = dist;
                nearestIndex = i;
            }
        }

        if (nearestIndex != -1 && minDist == 1) {
            // Враг рядом - атакуем
            Enemy enemy = enemies.get(nearestIndex);
            int damage = playerHero.calculateDamage();
            enemy.takeDamage(damage);

            addToBattleLog(playerHero.getName() + " attacks " + enemy.getName() + " for " + damage + " damage!", Color.LIGHTBLUE);

            if (!enemy.isAlive()) {
                addToBattleLog(enemy.getName() + " is defeated! +" + enemy.getGoldReward() + " gold, +" + enemy.getExperienceReward() + " exp", Color.GREENYELLOW);
                playerHero.addGold(enemy.getGoldReward());
                playerHero.addExperience(enemy.getExperienceReward());

                // Убираем врага с карты
                int[] pos = enemyPositions.get(nearestIndex);
                StackPane cell = (StackPane) mapGrid.getChildren().get(pos[1] * SIZE + pos[0]);
                cell.getChildren().remove(enemyViews.get(nearestIndex));
            }

            updateUI();

            // Враг контратакует
            if (enemy.isAlive()) {
                int enemyDamage = enemy.calculateDamage();
                playerHero.takeDamage(enemyDamage);
                addToBattleLog(enemy.getName() + " counterattacks for " + enemyDamage + " damage!", Color.RED);
                updateUI();
            }
        } else {
            addToBattleLog("No enemy nearby! Move closer to attack!", Color.ORANGE);
        }

        // Враг получает ответный ход
        enemyTurn();
    }

    private void enemyAttack(int enemyIndex) {
        Enemy enemy = enemies.get(enemyIndex);
        int damage = enemy.calculateDamage();
        playerHero.takeDamage(damage);
        addToBattleLog(enemy.getName() + " attacks you for " + damage + " damage!", Color.RED);

        if (!playerHero.isAlive()) {
            addToBattleLog("YOU HAVE BEEN DEFEATED!", Color.DARKRED);
        }
        updateUI();
    }

    private void checkNearbyEnemy() {
        for (int i = 0; i < enemies.size(); i++) {
            if (!enemies.get(i).isAlive()) continue;
            int[] pos = enemyPositions.get(i);
            if (Math.abs(pos[0] - heroX) + Math.abs(pos[1] - heroY) == 1) {
                addToBattleLog("An enemy is nearby! Press ATTACK!", Color.ORANGE);
                break;
            }
        }
    }

    private boolean isEnemyAt(int x, int y) {
        for (int[] pos : enemyPositions) {
            if (pos[0] == x && pos[1] == y) return true;
        }
        return false;
    }

    private void updateUI() {
        Platform.runLater(() -> {
            // Обновляем верхнюю панель
            Text hpText = (Text) ((HBox) ((BorderPane) stage.getScene().getRoot()).getTop()).getChildren().get(2);
            hpText.setText("HP: " + playerHero.getHealth() + "/" + playerHero.getMaxHealth());

            Text mpText = (Text) ((HBox) ((BorderPane) stage.getScene().getRoot()).getTop()).getChildren().get(3);
            mpText.setText("MP: " + playerHero.getMana() + "/" + playerHero.getMaxMana());

            Text goldText = (Text) ((HBox) ((BorderPane) stage.getScene().getRoot()).getTop()).getChildren().get(4);
            goldText.setText("Gold: " + playerHero.getGold());

            Text levelText = (Text) ((HBox) ((BorderPane) stage.getScene().getRoot()).getTop()).getChildren().get(1);
            levelText.setText("Level: " + playerHero.getLevel());

            if (!playerHero.isAlive()) {
                addToBattleLog("GAME OVER! Returning to menu...", Color.DARKRED);
                backToMenu();
            }
        });
    }

    private void startEnemyAI() {
        // AI уже работает через enemyTurn()
    }

    private void addToBattleLog(String message, Color color) {
        Platform.runLater(() -> {
            Label logEntry = new Label(message);
            logEntry.setFont(Font.font("Verdana", 11));
            logEntry.setTextFill(color);
            battleLog.getChildren().add(0, logEntry);

            while (battleLog.getChildren().size() > 20) {
                battleLog.getChildren().remove(battleLog.getChildren().size() - 1);
            }
        });
    }

    private Image loadHeroImage(String heroName) {
        try {
            File file = new File("images/" + heroName + ".png");
            if (file.exists()) {
                return new Image(file.toURI().toString());
            }
        } catch (Exception e) {}
        return null;
    }

    private Image loadEnemyImage(String enemyName) {
        try {
            String fileName = enemyName.toLowerCase().replace(" ", "");
            File file = new File("images/" + fileName + ".png");
            if (file.exists()) {
                return new Image(file.toURI().toString());
            }
        } catch (Exception e) {}
        return null;
    }

    private void backToMenu() {
        stage.close();
        GameMenu menu = new GameMenu();
        Stage menuStage = new Stage();
        menu.start(menuStage);
    }
}