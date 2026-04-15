package game.enemies;

public class FireLord extends Enemy {

    public FireLord() {
        super("Fire Lord Ozai", "Fire", 200, 100, 500, 200);
    }

    @Override
    public int calculateDamage() {
        return 40 + getLevel() * 5;
    }

    @Override
    public String getAbilityDescription() {
        return "Lightning Strike - deals " + calculateDamage() + " damage";
    }
}