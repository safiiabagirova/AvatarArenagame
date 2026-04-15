package game.enemies;

public class FireCommander extends Enemy {

    public FireCommander() {
        super("Fire Commander", "Fire", 100, 50, 100, 50);
    }

    @Override
    public int calculateDamage() {
        return 22 + getLevel() * 3;
    }

    @Override
    public String getAbilityDescription() {
        return "Fire Slash - deals " + calculateDamage() + " damage";
    }
}