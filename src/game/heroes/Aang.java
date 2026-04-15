package game.heroes;

public class Aang extends Hero {

    public Aang() {
        super("Aang", "Mage", "Air", 100, 120);
    }

    @Override
    public int calculateDamage() {
        // Маг наносит высокий урон
        return 25 + getLevel() * 5;
    }
}