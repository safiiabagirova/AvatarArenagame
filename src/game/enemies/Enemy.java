package game.enemies;

public abstract class Enemy {
    // Поля
    private String name;
    private String element;
    private int health;
    private int maxHealth;
    private int mana;
    private int maxMana;
    private int level;
    private int experienceReward;
    private int goldReward;

    // Конструктор
    public Enemy(String name, String element, int maxHealth, int maxMana, int expReward, int goldReward) {
        this.name = name;
        this.element = element;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.maxMana = maxMana;
        this.mana = maxMana;
        this.level = 1;
        this.experienceReward = expReward;
        this.goldReward = goldReward;
    }

    // Геттеры
    public String getName() { return name; }
    public String getElement() { return element; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getMana() { return mana; }
    public int getMaxMana() { return maxMana; }
    public int getLevel() { return level; }
    public int getExperienceReward() { return experienceReward; }
    public int getGoldReward() { return goldReward; }

    // Методы
    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void heal(int amount) {
        health += amount;
        if (health > maxHealth) health = maxHealth;
    }

    public boolean spendMana(int amount) {
        if (mana >= amount) {
            mana -= amount;
            return true;
        }
        return false;
    }

    // Абстрактные методы
    public abstract int calculateDamage();
    public abstract String getAbilityDescription();

    @Override
    public String toString() {
        return name + " ❤️" + health + "/" + maxHealth + " 💙" + mana + "/" + maxMana;
    }
}