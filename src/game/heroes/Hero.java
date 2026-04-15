package game.heroes;

public abstract class Hero {
    private String name;
    private String role;
    private String element;
    private int health;
    private int maxHealth;
    private int mana;
    private int maxMana;
    private int level;
    private int experience;
    private int gold;
    private boolean hasHelmet;

    public Hero(String name, String role, String element, int maxHealth, int maxMana) {
        this.name = name;
        this.role = role;
        this.element = element;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.maxMana = maxMana;
        this.mana = maxMana;
        this.level = 1;
        this.experience = 0;
        this.gold = 0;
        this.hasHelmet = false;
    }

    public String getName() { return name; }
    public String getRole() { return role; }
    public String getElement() { return element; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getMana() { return mana; }
    public int getMaxMana() { return maxMana; }
    public int getLevel() { return level; }
    public int getExperience() { return experience; }
    public int getGold() { return gold; }
    public boolean hasHelmet() { return hasHelmet; }

    public void takeDamage(int damage) {
        int finalDamage = damage;
        if (hasHelmet) {
            finalDamage = (int)(damage * 0.8);
            System.out.println(name + " blocked " + (damage - finalDamage) + " damage with helmet!");
        }
        health -= finalDamage;
        if (health < 0) health = 0;
    }

    public void heal(int amount) {
        health += amount;
        if (health > maxHealth) health = maxHealth;
    }

    public void restoreMana(int amount) {
        if (maxMana > 0) {
            mana += amount;
            if (mana > maxMana) mana = maxMana;
        }
    }

    public boolean spendMana(int amount) {
        if (mana >= amount) {
            mana -= amount;
            return true;
        }
        return false;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void addGold(int amount) {
        gold += amount;
        if (gold < 0) gold = 0;
    }

    public void buyHelmet() {
        this.hasHelmet = true;
    }

    public void addExperience(int exp) {
        experience += exp;
        if (experience >= level * 100) {
            level++;
            maxHealth += 20;
            health = maxHealth;
            maxMana += 10;
            mana = maxMana;
            System.out.println(name + " reached level " + level + "!");
        }
    }

    public abstract int calculateDamage();

    @Override
    public String toString() {
        String helmetIcon = hasHelmet ? "🛡️ " : "";
        return helmetIcon + name + " (Lv." + level + ") HP:" + health + "/" + maxHealth + " MP:" + mana + "/" + maxMana;
    }
}