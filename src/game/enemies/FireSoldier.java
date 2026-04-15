package game.enemies;

public class FireSoldier extends Enemy {

    public FireSoldier() {
        super("Fire Soldier", "Fire", 60, 30, 50, 20);
    }

    @Override
    public int calculateDamage() {
        return 15 + getLevel() * 2;
    }

    @Override
    public String getAbilityDescription() {
        return "Fireball - deals " + calculateDamage() + " damage";
    }
}