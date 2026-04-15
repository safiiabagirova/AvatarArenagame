package game.heroes;

public class Zuko extends Hero {

    public Zuko() {
        super("Zuko", "Fighter", "Fire", 110, 100);
    }

    @Override
    public int calculateDamage() {
        // Боец наносит хороший урон
        return 22 + getLevel() * 5;
    }
}